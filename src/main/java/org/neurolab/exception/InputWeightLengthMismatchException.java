package org.neurolab.exception;

public class InputWeightLengthMismatchException extends NeuronalDysfunctionException {

    public InputWeightLengthMismatchException() {
        super("Inputs and weights length are mismatch.");
    }
    public InputWeightLengthMismatchException(String message) {
        super(message);
    }

    public InputWeightLengthMismatchException(String message, Throwable cause) {
        super(message, cause);
    }
}
