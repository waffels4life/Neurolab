package org.neurolab.neuron;

@FunctionalInterface
public interface Neuron {
    double predict(double[] inputs);
}
