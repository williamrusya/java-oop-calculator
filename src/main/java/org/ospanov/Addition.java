package org.ospanov;

public class Addition extends Operation {
    public Addition() {
        super("+");
    }

    @Override
    public double calculate(double left, double right) {
        return left + right;
    }
}
