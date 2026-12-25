package dev.sinesas;
import org.neo4j.driver.Driver;
import org.neo4j.driver.Values;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@SpringBootApplication
@RestController
public class Rutas implements ApplicationRunner {
    public static void main(String[] args){SpringApplication.run(Rutas.class,args);}
    private final Driver driver;
    Rutas(Driver driver){this.driver=driver;}

    // Red ficticia para aprender grafos. Cada tramo tiene el mismo coste.
    public void run(ApplicationArguments args){
        try(var s=driver.session()){
            s.run("CREATE CONSTRAINT parada IF NOT EXISTS FOR (p:Parada) REQUIRE p.nombre IS UNIQUE").consume();
            s.run("""
                UNWIND [['Kakariko','Hatelia'],['Hatelia','Tarrey'],['Tarrey','Akkala'],
                        ['Kakariko','Rancho'],['Rancho','Akkala']] AS t
                MERGE (a:Parada {nombre:t[0]}) MERGE (b:Parada {nombre:t[1]})
                MERGE (a)-[:CAMINO]->(b)
                """).consume();
        }
    }
    @GetMapping("/rutas/{destino}")
    ResponseEntity<List<String>> ruta(@PathVariable String destino){
        try(var s=driver.session()){
            var result=s.run("""
                MATCH (a:Parada {nombre:'Kakariko'}), (b:Parada {nombre:$destino})
                MATCH p=shortestPath((a)-[:CAMINO*1..8]-(b))
                RETURN [n IN nodes(p) | n.nombre] AS paradas
                """,Values.parameters("destino",destino));
            if(!result.hasNext())return ResponseEntity.notFound().build();
            return ResponseEntity.ok(result.single().get("paradas").asList(v->v.asString()));
        }
    }
}
