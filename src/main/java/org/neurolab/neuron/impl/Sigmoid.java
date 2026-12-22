package org.neurolab.neuron.impl;

import org.neurolab.exception.InputWeightLengthMismatchException;
import org.neurolab.neuron.Neuron;

import java.util.Objects;

public final class Sigmoid implements Neuron {

    private final double[] weights;

    private double bias;

    private String name;

    public Sigmoid(double[] weights, double bias, String name) {
        this(weights, bias);
        this.name = Objects.requireNonNull(name);
    }

    public Sigmoid(double[] weights, double bias) {
        Objects.requireNonNull(weights);
        this.weights = weights.clone();
        this.bias = bias;
    }


    /*
     * I want to start very simply, with an example.
     *
     * We have a neuron that we want to use to determine whether an email is spam or not.
     * For this purpose, we define three inputs for it, as follows.
     *
     *      [x1] Number of links in the email
     *      [x2] Suspicious expressions (which could themselves be implemented by another neuron)
     *      [x3] Presence of promotional phrases (expandable by shared neurons)
     *
     * Each input has a weight that determines its level of importance.
     *
     * The problem is that the output value lacks full maturity. For this reason, we use a formula
     * called 'Sigmoid' to process the data and convert it into a reliable output.
     *
     * An interesting feature of this formula is its derivative, which exhibits a slight upward trend
     * at both the high and low ends of the scale. This means that its coefficient of variation reaches
     * a minimum at the extreme ends of the range.
     *
     * For the gradient, we have two things:
     *      [1] Neuron error level.
     *      [2] The sensitivity of the neuron's output to changes in its input.
     *
     * and the rest is history.
     */
    @Override public double predict(double[] inputs) {
        Objects.requireNonNull(inputs);
        validateLength(inputs, this.weights);

        double sum = bias;
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * this.weights[i];
        }

        return 1.0 / (1.0 + Math.exp(-sum));
    }

    @Override public void learn(double[] inputs, double target, double learningRate) {
        double predict = predict(inputs);
        double error = target - predict;
        double gradient = error * predict * (1 - predict);

        for (int i = 0; i < inputs.length; i++) {
            this.weights[i] = this.weights[i] - (learningRate * gradient * inputs[i]);
        }

        this.bias = this.bias - learningRate * gradient;
    }

    private static void validateLength(double[] inputs, double[] weights) {
        Objects.requireNonNull(inputs);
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
