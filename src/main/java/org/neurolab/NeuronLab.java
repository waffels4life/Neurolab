package org.neurolab;

import org.neurolab.singleNeuron.Neuron;

public class NeuronLab {
    public static void main(String[] args) {
        Neuron neuron = new Neuron(new double[]{1.0, 1.0}, -1.5);

        System.out.println(neuron.predict(new double[]{0, 0}));
        System.out.println(neuron.predict(new double[]{0, 1}));
        System.out.println(neuron.predict(new double[]{1, 0}));
        System.out.println(neuron.predict(new double[]{1, 1}));
    }
}