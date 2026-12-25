package dev.sinesas.hyrule;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PricingTest {
    @Test void strategies() {
        Catalog catalog = item -> 40;
        var pack = new Bundle("bow",2);
        assertEquals(80,new Pricing(catalog, n -> n).quote(pack).total());
        assertEquals(72,new Pricing(catalog, n -> n - n/10).quote(pack).total());
    }
    @Test void invalidStrategy() {
        var bad = new Pricing(item -> 40, n -> n + 1);
        assertThrows(IllegalArgumentException.class, () -> bad.quote(new Bundle("bow",1)));
    }
    @Test void overflow() {
        var large = new Pricing(item -> Integer.MAX_VALUE, n -> n);
        assertThrows(ArithmeticException.class, () -> large.quote(new Bundle("bow",2)));
    }
}
