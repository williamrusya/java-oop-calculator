package org.ospanov;

public abstract class Operation {
    private final String symbol;

    protected Operation(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public abstract double calculate(double left, double right);
}
