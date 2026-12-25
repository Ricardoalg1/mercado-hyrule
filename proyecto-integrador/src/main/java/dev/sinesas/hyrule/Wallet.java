package dev.sinesas.hyrule;

final class Wallet {
    private int balance;
    Wallet(int initial) {
        if (initial < 0) throw new IllegalArgumentException("Negative balance");
        balance = initial;
    }
    int balance() { return balance; }
    void spend(int amount) {
        if (amount <= 0 || amount > balance) throw new IllegalArgumentException("Invalid payment");
        balance -= amount;
    }
}

record Bundle(String item, int units) {
    Bundle {
        if (item == null || item.isBlank() || units < 1 || units > 10)
            throw new IllegalArgumentException("Invalid bundle");
    }
}
