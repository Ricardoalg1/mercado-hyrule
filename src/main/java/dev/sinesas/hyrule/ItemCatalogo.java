package dev.sinesas.hyrule;

interface Cotizable {
    int calcularPrecioFinal();
    default int lote(int unidades) {
        if (unidades < 1) throw new IllegalArgumentException();
        return Math.multiplyExact(calcularPrecioFinal(), unidades);
    }
}
abstract class ItemCatalogo implements Cotizable {
    private final Producto producto;
    ItemCatalogo(Producto producto) { this.producto = producto; }
    protected int base() { return producto.precio(); }
    public abstract int calcularPrecioFinal();
    Producto ficha() {
        return new Producto(producto.id(),producto.nombre(),calcularPrecioFinal(),producto.stock());
    }
}
final class Bebida extends ItemCatalogo {
    Bebida(Producto p) { super(p); }
    @Override public int calcularPrecioFinal() { return Math.addExact(base(), 2); }
}
final class Alimento extends ItemCatalogo {
    Alimento(Producto p) { super(p); }
    @Override public int calcularPrecioFinal() { return Math.max(1, base() - 3); }
}
