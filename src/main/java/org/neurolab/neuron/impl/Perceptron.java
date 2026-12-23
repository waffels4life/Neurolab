package org.neurolab.neuron.impl;

import org.neurolab.exception.InputWeightLengthMismatchException;
import org.neurolab.neuron.Neuron;

import java.util.Objects;

public final class Perceptron implements Neuron {
    private final double[] weights;

    private double bias;

    private String name;

    public Perceptron(double[] weights, double bias, String name) {
        this(weights, bias);
        this.name = Objects.requireNonNull(name);
    }

    public Perceptron(double[] weights, double bias) {
        Objects.requireNonNull(weights, "weights must not be null");
        if (weights.length == 0) {
            throw new IllegalArgumentException("weights must not be empty");
        }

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

        return sum > 0 ? 1 : 0;
    }

    @Override public void learn(double[] inputs, double target, double learningRate) {
        double error = target - predict(inputs);
        if (error == 0) return;

        for (int i = 0; i < this.weights.length; i++) {
            this.weights[i] += learningRate * error * inputs[i];
        }

        this.bias += learningRate * error;
    }

    private static void validateLength(double[] inputs, double[] weights) {
        if (inputs.length != weights.length) {
            throw new InputWeightLengthMismatchException(
                    "Input and Weight length miss matched. "
                            + "[Input: " + inputs.length + "]"
                            + "[Weight: " + weights.length + "]"
            );
        }
    }

    public double[] getWeights() {
        return this.weights.clone();
    }

    public double getBias() {
        return this.bias;
    }

    public String getName() {
        return this.name;
    }
}
