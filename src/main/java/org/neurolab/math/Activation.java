package org.neurolab.math;

public final class Activation {

    private Activation() {}

    public static double sigmoid(double x) {
        return 1.0 / (1.0 + Math.exp(-x));
    }

    public static void main(String[] args) {
        for (int x = -10; x <= 10; x += 2) {
            System.out.println("sigmoid(" + x + ") = " + sigmoid(x));
        }
    }
}
