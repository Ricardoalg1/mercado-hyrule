package dev.sinesas.hyrule;

import java.util.ArrayList;

// Datos de práctica. Los precios se expresan en rupias enteras.
public class Main {
    public static void main(String[] args) {
        long id = 3_000_000_001L;
        byte marca = (byte) 0xFF;
        int codigo = Byte.toUnsignedInt(marca);
        int stock = 0;
        for (int caja : new int[]{2, 3, 0}) {
            if (caja == 0) continue;
            stock += caja;
        }
        boolean disponible = stock > 0;
        var inventario = new ArrayList<Producto>();
        inventario.add(new Producto(id, "Leche Lon Lon", 20, stock));
        var primero = inventario.get(0);
        if (disponible && primero.id().equals(id))
            System.out.println(codigo + " · " + primero.nombre() + " · " + primero.stock());
    }
}

record Producto(Long id, String nombre, int precio, Integer stock) {
    Producto {
        if (id == null || id <= 0 || nombre == null || nombre.isBlank() || precio <= 0
                || stock == null || stock < 0) throw new IllegalArgumentException("Producto inválido");
    }
}
