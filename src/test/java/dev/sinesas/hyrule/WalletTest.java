package dev.sinesas.hyrule;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WalletTest {
    @Test void spend() {
        Wallet w = new Wallet(40);
        w.spend(15);
        assertEquals(25, w.balance());
        w.spend(25);
        assertEquals(0, w.balance());
    }
    @Test void rejectedPaymentKeepsBalance() {
        Wallet w = new Wallet(10);
        for (int amount : new int[]{0,-1,11})
            assertThrows(IllegalArgumentException.class, () -> w.spend(amount));
        assertEquals(10, w.balance());
    }
    @Test void boundaries() {
        assertThrows(IllegalArgumentException.class, () -> new Wallet(-1));
        assertThrows(IllegalArgumentException.class, () -> new Bundle("bow",11));
        assertEquals(new Bundle("bow",1), new Bundle("bow",1));
    }
}
