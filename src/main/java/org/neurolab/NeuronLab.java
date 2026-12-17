package org.neurolab;

import org.neurolab.singleNeuron.Neuron;

public class NeuronLab {
    public static void main(String[] args) {
        Neuron neuron = new Neuron(new double[]{0, 0}, 0);

        double[][] inputs = {{0, 0}, {0, 1}, {1, 0}, {1, 1}};
        double[] targets = {0, 1, 1, 0};

        for (int epoch = 1; epoch <= 20; epoch++) {
            int mistakes = 0;
            for (int i = 0; i < inputs.length; i++) {
                if (neuron.predict(inputs[i]) != targets[i]) {
                    mistakes++;
                }
                neuron.learn(inputs[i], targets[i], 1.0);
            }
            System.out.println("epoch " + epoch + " mistakes: " + mistakes);
        }
    }
}