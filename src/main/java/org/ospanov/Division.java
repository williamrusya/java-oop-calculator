package org.ospanov;

public class Division extends Operation {
    public Division() {
        super("/");
    }

    @Override
    public double calculate(double left, double right) {
        if (right == 0) {
            throw new ArithmeticException("На ноль делить нельзя.");
        }
        return left / right;
    }
}
