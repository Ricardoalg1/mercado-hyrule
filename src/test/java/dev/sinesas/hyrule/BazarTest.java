package dev.sinesas.hyrule;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.oauth2.jwt.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties={"LAB_PASSWORD=solo-prueba-local","catalogo.nombre=Tarrey"})
@AutoConfigureMockMvc
class BazarTest {
    @Autowired MockMvc mvc;
    @Autowired JwtEncoder emisor;
    @Autowired ObjectMapper mapper;
    String pase() throws Exception {
        var response=mvc.perform(post("/pases").contentType("application/json")
           .content("{\"nombre\":\"traveler\",\"clave\":\"solo-prueba-local\"}"))
           .andExpect(status().isOk()).andExpect(header().string("Cache-Control","no-store"))
           .andReturn().getResponse();
        return "Bearer "+mapper.readTree(response.getContentAsString()).get("token").asText();
    }
    @Test void consola() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
        assertThrows(IllegalArgumentException.class,()->new Producto(1L,"x",4,-1));
        assertEquals(0,new Producto(3L,"Sal",5,0).stock());
    }
    @Test void recetas() {
        var p=new Producto(1L,"Leche",20,5);
        assertEquals(44,new Bebida(p).lote(2));
        assertEquals(1,new Alimento(new Producto(2L,"Manzana",2,4)).calcularPrecioFinal());
    }
    @Test void inventario() {
        var repo=new ProductoMemoryRepository();
        var puesto=new Puesto(repo);
        var p=new Producto(2L,"Arco",40,2);
        assertTrue(repo.crear(p));
        assertFalse(repo.crear(p));
        repo.crear(new Producto(1L,"Piedra",2,0));
        assertEquals(1L,repo.obtenerTodos().get(0).id());
        assertEquals(List.of(p),puesto.disponibles());
        assertEquals(80,puesto.cotizar(2L,2).orElseThrow().total());
        assertTrue(puesto.cotizar(2L,3).isEmpty());
    }
    @Test void acceso() throws Exception {
        mvc.perform(get("/productos")).andExpect(status().isUnauthorized());
        mvc.perform(post("/pases").contentType("application/json").content("{\"nombre\":\"traveler\",\"clave\":\"incorrecta\"}"))
            .andExpect(status().isUnauthorized());
        var jwt=JwtClaimsSet.builder().issuer(Pase.ISS).subject("traveler").audience(List.of("otra"))
            .expiresAt(Instant.now().plusSeconds(60)).claim("scope","bazar").build();
        mvc.perform(get("/productos").header("Authorization","Bearer "+emisor.encode(JwtEncoderParameters.from(jwt)).getTokenValue()))
            .andExpect(status().isUnauthorized());
    }
    @Test void origen() throws Exception {
        mvc.perform(options("/productos").header("Origin","http://127.0.0.1:4200")
            .header("Access-Control-Request-Method","GET")).andExpect(status().isOk())
            .andExpect(header().string("Access-Control-Allow-Origin","http://127.0.0.1:4200"));
        mvc.perform(options("/productos").header("Origin","https://ejemplo.invalid")
            .header("Access-Control-Request-Method","GET")).andExpect(status().isForbidden());
    }
    @Test void cartel() throws Exception {
        mvc.perform(get("/productos/cartel").header("Authorization",pase()))
            .andExpect(jsonPath("$.nombre").value("Tarrey"));
    }
    @Test void mercado() throws Exception {
        String t=pase(),h="Authorization",json="application/json",url="/productos";
        String body="{\"id\":73,\"nombre\":\"Escudo de madera\",\"precio\":30,\"stock\":2}";
        mvc.perform(post(url).header(h,t).contentType(json).content(body.replace("30","0"))).andExpect(status().isBadRequest());
        mvc.perform(post(url).header(h,t).contentType(json).content(body)).andExpect(status().isCreated()).andExpect(header().string("Location","/productos/73"));
        mvc.perform(post(url).header(h,t).contentType(json).content(body)).andExpect(status().isConflict());
        mvc.perform(get(url+"/73/cotizacion?unidades=2").header(h,t)).andExpect(jsonPath("$.total").value(60));
        mvc.perform(put(url+"/73").header(h,t).contentType(json).content(body.replace("30","32"))).andExpect(status().isOk());
        mvc.perform(get(url+"/73").header(h,t)).andExpect(jsonPath("$.precio").value(32));
        mvc.perform(delete(url+"/73").header(h,t)).andExpect(status().isNoContent());
        mvc.perform(get(url+"/73").header(h,t)).andExpect(status().isNotFound());
    }

    @Test void feriaProtegida() throws Exception {
        var ruta="/productos/feria?demanda=240&puestos=3&cache=";
        mvc.perform(get(ruta+"50")).andExpect(status().isUnauthorized());
        mvc.perform(get(ruta+"50").header("Authorization",pase())).andExpect(status().isOk())
            .andExpect(jsonPath("$.atendidas").value(240)).andExpect(jsonPath("$.lecturas").value(120));
        mvc.perform(get(ruta+"101").header("Authorization",pase())).andExpect(status().isBadRequest());
    }
}
