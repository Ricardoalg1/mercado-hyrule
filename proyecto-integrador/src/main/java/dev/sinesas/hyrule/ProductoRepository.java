package dev.sinesas.hyrule;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

interface ProductoRepository {
    List<Producto> obtenerTodos();
    Optional<Producto> buscarPorId(Long id);
    boolean crear(Producto producto);
    boolean reemplazar(Producto producto);
    boolean borrar(Long id);
}
final class ProductoMemoryRepository implements ProductoRepository {
    private final Map<Long,Producto> filas = new ConcurrentHashMap<>();
    public List<Producto> obtenerTodos() {
        return filas.values().stream().sorted(Comparator.comparing(Producto::id)).toList();
    }
    public Optional<Producto> buscarPorId(Long id) { return Optional.ofNullable(filas.get(id)); }
    public boolean crear(Producto p) { return filas.putIfAbsent(p.id(),p) == null; }
    public boolean reemplazar(Producto p) { return filas.replace(p.id(),p) != null; }
    public boolean borrar(Long id) { return filas.remove(id) != null; }
}

final class Puesto {
    private final ProductoRepository repo;
    Puesto(ProductoRepository repo) { this.repo=repo; }
    List<Producto> disponibles() {
        return repo.obtenerTodos().stream().filter(p -> p.stock() > 0).toList();
    }
    Optional<Quote> cotizar(Long id, int unidades) {
        return repo.buscarPorId(id).filter(p -> p.stock() >= unidades).map(p ->
            new Pricing(nombre -> p.precio(), n -> n).quote(new Bundle(p.nombre(),unidades)));
    }
}
