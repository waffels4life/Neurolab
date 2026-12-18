package org.neurolab.singleNeuron;

public final class NeuronExplosion {
    public static void explode() {
        double w = 1.0;
        double learningRate = 1.1;

        for (int step = 1; step <= 5000; step++) {
            w = w - learningRate * 2 * w;
            if (step % 500 == 0) {
                System.out.println("step " + step + " w = " + w);
            }
        }
    }

    public static void main(String[] args) {
        explode();
    }
}
