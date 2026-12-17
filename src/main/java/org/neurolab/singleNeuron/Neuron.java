package org.neurolab.singleNeuron;

import org.neurolab.exception.InputWeightLengthMissMatchException;

import java.util.Objects;

public final class Neuron {
    private final double[] weights;

    private final double bias;

    public Neuron(double[] weights, double bias) {
        this.weights = weights.clone();
        this.bias = bias;
    }

    public double predict(double[] inputs) {
        validateLength(inputs, weights);

        double sum = this.bias;
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * weights[i];
        }

        return sum > 0 ? 1 : 0;
    }

    private static void validateLength(double[] inputs, double[] weights) {
        if (inputs.length != weights.length) {
            throw new InputWeightLengthMissMatchException(
                    "Input and Weight length miss matched. "
                            + "[Input: " + inputs.length + "]"
                            + "[Weight: " + weights.length + "]"
            );
        }
    }
}
