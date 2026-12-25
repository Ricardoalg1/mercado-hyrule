package dev.sinesas.hyrule;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.util.List;

record Formulario(@Positive long id, @NotBlank @Size(max=60) String nombre,
    @Min(1) @Max(1000000) int precio, @NotNull @Min(0) Integer stock) {
    Producto producto() { return new Producto(id, nombre.strip(), precio, stock); }
}
@RestController
@RequestMapping("/productos")
class ProductoController {
    private final ProductoRepository repo;
    private final Puesto puesto;
    ProductoController(ProductoRepository repo) {
        this.repo=repo;
        this.puesto=new Puesto(repo);
    }
    @GetMapping
    List<Producto> lista() { return repo.obtenerTodos(); }

    @GetMapping("/{id}")
    ResponseEntity<Producto> uno(@PathVariable Long id) {
        return ResponseEntity.of(repo.buscarPorId(id));
    }

    @PostMapping
    ResponseEntity<Producto> alta(@Valid @RequestBody Formulario form) {
        Producto p=form.producto();
        if (!repo.crear(p)) throw new ResponseStatusException(HttpStatus.CONFLICT);
        return ResponseEntity.created(URI.create("/productos/"+p.id())).body(p);
    }

    @PutMapping("/{id}")
    Producto editar(@PathVariable Long id, @Valid @RequestBody Formulario form) {
        if (id != form.id()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        if (!repo.reemplazar(form.producto())) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return form.producto();
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> baja(@PathVariable Long id) {
        if (!repo.borrar(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/cotizacion")
    ResponseEntity<Quote> total(@PathVariable Long id, @RequestParam int unidades) {
        if (unidades<1 || unidades>10) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        return ResponseEntity.of(puesto.cotizar(id,unidades));
    }
}
