package org.neurolab.neuron;

public interface Neuron {
    double predict(double[] inputs);

    void learn(double[] inputs, double target, double learningRate);
}
