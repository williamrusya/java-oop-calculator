package org.ospanov;

public class Subtraction extends Operation {
    public Subtraction() {
        super("-");
    }

    @Override
    public double calculate(double left, double right) {
        return left - right;
    }
}
