package org.neurolab.exception;

public class InputWeightLengthMisMatchException extends NeuronalDysfunctionException {

    public InputWeightLengthMisMatchException() {
        super();
    }
    public InputWeightLengthMisMatchException(String message) {
        super(message);
    }

    public InputWeightLengthMisMatchException(String message, Throwable cause) {
        super(message, cause);
    }
}
