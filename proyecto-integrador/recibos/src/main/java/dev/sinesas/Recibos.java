package dev.sinesas;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@SpringBootApplication
@RestController
public class Recibos {
    public static void main(String[] args){SpringApplication.run(Recibos.class,args);}
    private final MongoTemplate mongo;
    Recibos(MongoTemplate mongo){this.mongo=mongo;}

    @GetMapping("/listo")
    void listo(){mongo.getCollection("recibos").find().limit(1).first();}
    @Document("recibos")
    record Recibo(@Id String id, long producto, String nombre, int unidades, int total, String destino, List<String> ruta){}
    @GetMapping("/recibos/{id}")
    ResponseEntity<Recibo> leer(@PathVariable String id){
        var doc=mongo.findById(id,Recibo.class);
        return doc==null?ResponseEntity.notFound().build():ResponseEntity.ok(doc);
    }
    @PutMapping("/recibos/{id}")
    ResponseEntity<Void> guardar(@PathVariable String id,@RequestBody Recibo r){
        if(!id.equals(r.id())||r.unidades()<1||r.total()<1)return ResponseEntity.badRequest().build();
        // El índice único de _id evita duplicar una venta al repetir el envío.
        try {mongo.insert(r);return ResponseEntity.status(201).build();}
        catch(DuplicateKeyException repetido){
            return ResponseEntity.status(r.equals(mongo.findById(id,Recibo.class))?200:409).build();
        }
    }
}
