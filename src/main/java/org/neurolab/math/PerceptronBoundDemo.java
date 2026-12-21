package org.neurolab.math;

import org.neurolab.exception.InputWeightLengthMismatchException;

import java.util.Objects;

public final class PerceptronBoundDemo {

    public static void main(String[] args) {

        // [x1, x2, bias]
        double[][] x = {
                {0, 0, 1},
                {0, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        /*
         * This is a presentation of the expected answers.
         *
         * [Supervised Learning]
         * In this type of problem, we already have the answers, and we simply want to train the
         * machine (or the neuron) using the answers we possess.
         *
         * Mathematically, this problem can be solved using a simple Perceptron.
         *      (0,0) -> -1
         *      (0,1) -> -1
         *      (1,0) -> -1
         *      (1,1) ->  1
         * Because we can find a line that separates the first three samples from the fourth sample.
         *
         * We call this property "linear separability".
         *      (0,1) -       (1,1) +
         *      (0,0) -       (1,0) -
         */
        double[] y = {-1, -1, -1, 1};

        double[] ideal = {1, 1, -1.5};

        double idealLength = length(ideal);
        double gamma = Double.POSITIVE_INFINITY;
        double r = 0;

        for (int i = 0; i < x.length; i++) {
            gamma = Math.min(gamma, y[i] * dot(ideal, x[i]) / idealLength);
            r = Math.max(r, length(x[i]));
        }

        double bound = Math.pow(r / gamma, 2);
        System.out.println("gamma = " + gamma + ", R = " + r);
        System.out.println("proof says: at most " + bound + " mistakes");

        double[] w = new double[3];
        int mistakes = 0;
        boolean changed = true;

        while (changed) {
            changed = false;
            for (int i = 0; i < x.length; i++) {
                if (y[i] * dot(w, x[i]) <= 0) {
                    for (int j = 0; j < w.length; j++) {
                        w[j] += y[i] * x[i][j];
                    }
                    mistakes++;
                    double wDotIdeal = dot(w, ideal) / idealLength;
                    System.out.println(
                            "k=" + mistakes
                                    + "  w.w* = " + wDotIdeal + " >= " + (mistakes * gamma)
                                    + "  |  |w|^2 = " + dot(w, w) + " <= " + (mistakes * r * r)
                    );
                    changed = true;
                }
            }
        }

        System.out.println("real mistakes: " + mistakes);
    }

    /*
     * ex:
     *      a = [2,3]
     *      b = [4,5]
     *      a.b = (2 * 4) + (3 * 5)
     *          => 8 + 15 = 23
     *
     * - why we even need this?
     *      The Perceptron requires a weight vector to make decisions,
     *      which we call [Weight Vector (w)]
     */
    private static double dot(double[] a, double[] b) {
        Objects.requireNonNull(a);
        Objects.requireNonNull(b);

        if (a.length != b.length) {
            throw new InputWeightLengthMismatchException();
        }
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i] * b[i];
        }
        return sum;
    }

    private static double length(double[] a) {
        return Math.sqrt(dot(a, a));
    }
}
