package org.neurolab.neuron.impl;

import org.neurolab.exception.InputWeightLengthMismatchException;
import org.neurolab.neuron.Neuron;

import java.util.Objects;

public final class Linear implements Neuron {

    private final double[] weights;

    private double bias;

    private String name;

    public Linear(double[] weights, double bias, String name) {
        this(weights, bias);
        this.name = Objects.requireNonNull(name);
    }

    public Linear(double[] weights, double bias) {
        Objects.requireNonNull(weights);
        this.weights = weights.clone();
        this.bias = bias;
    }

    @Override public double predict(double[] inputs) {
        Objects.requireNonNull(inputs);
        validateLength(inputs, this.weights);

        double sum = this.bias;
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * this.weights[i];
        }

        return sum;
    }

    @Override public void learn(double[] inputs, double target, double learningRate) {
        double error = target - predict(inputs);
        if (error == 0) return;

        for (int i = 0; i < inputs.length; i++) {
            this.weights[i] += learningRate * error * inputs[i];
        }

        this.bias += learningRate * error;
    }

    private static void validateLength(double[] inputs, double[] weights) {
        Objects.requireNonNull(weights);

        if (inputs.length != weights.length) {
            throw new InputWeightLengthMismatchException(
                    "Input and Weight length miss matched. "
                            + "[Input: " + inputs.length + "]"
                            + "[Weight: " + weights.length + "]"
            );
        }
    }

    public double[] getWeights() {
        return weights.clone();
    }

    public double getBias() {
        return bias;
    }

    public String getName() {
        return name;
    }
}
