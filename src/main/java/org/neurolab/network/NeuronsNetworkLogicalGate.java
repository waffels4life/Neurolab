package org.neurolab.network;

import org.neurolab.neuron.impl.Perceptron;

public final class NeuronsNetworkLogicalGate {
    private static final double LEARNING_RATE = 0.5;
    private static final int MAX_EPOCHS = 100;

    private static final double[][] INPUTS = {
            {0, 0},
            {0, 1},
            {1, 0},
            {1, 1}
    };

    /*
     * ex:
     *
     * AND learned in 6 epochs
     * OR learned in 4 epochs
     * NAND learned in 6 epochs
     * input 0.0,0.0 -> 0.0 (expected 0.0)
     * input 0.0,1.0 -> 1.0 (expected 1.0)
     * input 1.0,0.0 -> 1.0 (expected 1.0)
     * input 1.0,1.0 -> 0.0 (expected 0.0)
     */
    public static void startNetwork() {
        Perceptron andNeuron = new Perceptron(new double[]{0, 0}, 0, "AND");
        Perceptron orNeuron = new Perceptron(new double[]{0, 0}, 0, "OR");
        Perceptron nandNeuron = new Perceptron(new double[]{0, 0}, 0, "NAND");

        train(andNeuron, new double[]{0, 0, 0, 1});
        train(orNeuron, new double[]{0, 1, 1, 1});
        train(nandNeuron, new double[]{1, 1, 1, 0});

        double[] expected = {0, 1, 1, 0};
        for (int i = 0; i < INPUTS.length; i++) {
            double orOut = orNeuron.predict(INPUTS[i]);
            double nandOut = nandNeuron.predict(INPUTS[i]);
            double result = andNeuron.predict(new double[]{orOut, nandOut});

            System.out.println(
                    "input " + INPUTS[i][0] + "," + INPUTS[i][1]
                            + " -> " + result + " (expected " + expected[i] + ")"
            );
        }
    }

    private static void train(Perceptron neuron, double[] targets) {
        for (int epoch = 1; epoch <= MAX_EPOCHS; epoch++) {
            int mistakes = 0;
            for (int i = 0; i < INPUTS.length; i++) {
                if (neuron.predict(INPUTS[i]) != targets[i]) {
                    mistakes++;
                }

                neuron.learn(INPUTS[i], targets[i], LEARNING_RATE);
            }
            if (mistakes == 0) {
                System.out.println(
                        neuron.getName() + " learned in " + epoch + " epochs"
                );
                return;
            }
        }
        throw new IllegalStateException(
                neuron.getName() + " did not learn in " + MAX_EPOCHS + " epochs"
        );
    }
}
