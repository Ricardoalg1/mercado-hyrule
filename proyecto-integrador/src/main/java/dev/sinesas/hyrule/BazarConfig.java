package dev.sinesas.hyrule;
import org.springframework.boot.context.properties.bind.DefaultValue;

import org.springframework.context.annotation.*;
import org.springframework.boot.context.properties.*;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.repository.CrudRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.persistence.*;
import java.util.*;

@ConfigurationProperties(prefix="catalogo")
record Ajustes(@DefaultValue("Kakariko") String nombre) {}

@Configuration
@EnableConfigurationProperties(Ajustes.class)
class BazarConfig {
    @Bean @Profile("memoria")
    ProductoRepository memoria() { return new ProductoMemoryRepository(); }
    @Bean @Profile("!memoria")
    ProductoRepository persistencia(Filas filas) { return new AdaptadorJpa(filas); }
    @Bean ApplicationRunner apertura(ProductoRepository repo) {
        return args -> {
            var leche=new Bebida(new Producto(1L,"Leche Lon Lon",20,5));
            var fruta=new Alimento(new Producto(2L,"Manzana de Hatelia",10,8));
            for (ItemCatalogo item : List.of(leche,fruta))
                if (repo.buscarPorId(item.ficha().id()).isEmpty()) repo.crear(item.ficha());
        };
    }
}
@RestController
class Cartel {
    private final Ajustes ajustes;
    Cartel(Ajustes ajustes) { this.ajustes=ajustes; }
    @GetMapping("/productos/cartel")
    Ajustes titulo() { return ajustes; }
}

@Entity
@Table(name="productos")
class FilaProducto {
    @Id Long id;
    @Version Long version;
    String nombre;
    int precio;
    int stock;
    protected FilaProducto() {}
    FilaProducto(Producto p) { id=p.id(); copiar(p); }
    void copiar(Producto p) { nombre=p.nombre(); precio=p.precio(); stock=p.stock(); }
    Producto ficha() { return new Producto(id,nombre,precio,stock); }
}

interface Filas extends CrudRepository<FilaProducto,Long> {
    List<FilaProducto> findAllByOrderByIdAsc();
}

class AdaptadorJpa implements ProductoRepository {
    private final Filas filas;
    AdaptadorJpa(Filas filas) { this.filas=filas; }
    public List<Producto> obtenerTodos() {
        return filas.findAllByOrderByIdAsc().stream().map(FilaProducto::ficha).toList();
    }
    public Optional<Producto> buscarPorId(Long id) { return filas.findById(id).map(FilaProducto::ficha); }
    public boolean crear(Producto p) {
        try { filas.save(new FilaProducto(p)); return true; }
        catch (DataIntegrityViolationException e) {
            if(filas.existsById(p.id())) return false;
            throw e;
        }
    }
    @Transactional
    public boolean reemplazar(Producto p) {
        return filas.findById(p.id()).map(f -> { f.copiar(p); return true; }).orElse(false);
    }
    @Transactional
    public boolean borrar(Long id) {
        return filas.findById(id).map(f -> { filas.delete(f); return true; }).orElse(false);
    }
}
