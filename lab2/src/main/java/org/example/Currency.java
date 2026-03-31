package org.example;

public enum Currency {
    MNT("₮"), USD("$"), EUR("€"), JPY("¥");

    private final String symbol;

    Currency(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return this.symbol;
    }
}
