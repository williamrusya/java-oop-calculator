package org.ospanov;

public class Multiplication extends Operation {
    public Multiplication() {
        super("*");
    }

    @Override
    public double calculate(double left, double right) {
        return left * right;
    }
}
