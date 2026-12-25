package dev.sinesas.hyrule;

@FunctionalInterface
interface Catalog {
    int unitPrice(String item);
}
@FunctionalInterface
interface Discount {
    int apply(int subtotal);
}
record Quote(String item, int units, int total) {}

final class Pricing {
    private final Catalog catalog;
    private final Discount discount;
    Pricing(Catalog catalog, Discount discount) {
        this.catalog = catalog;
        this.discount = discount;
    }
    Quote quote(Bundle bundle) {
        int unit = catalog.unitPrice(bundle.item());
        if (unit < 1) throw new IllegalArgumentException("Invalid price");
        int subtotal = Math.multiplyExact(unit, bundle.units());
        int total = discount.apply(subtotal);
        if (total < 0 || total > subtotal) throw new IllegalArgumentException("Invalid discount");
        return new Quote(bundle.item(), bundle.units(), total);
    }
}
