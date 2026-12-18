package org.neurolab.exception;

public class InputWeightLengthMissMatchException extends NeuronalDysfunctionException {

    public InputWeightLengthMissMatchException() {
        super();
    }
    public InputWeightLengthMissMatchException(String message) {
        super(message);
    }

    public InputWeightLengthMissMatchException(String message, Throwable cause) {
        super(message, cause);
    }
}
