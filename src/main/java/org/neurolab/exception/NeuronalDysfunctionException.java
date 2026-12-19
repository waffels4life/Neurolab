package org.neurolab.exception;

import java.io.Serial;

public class NeuronalDysfunctionException extends RuntimeException {

    @Serial private static final long serialVersionUID = 1L;

    public NeuronalDysfunctionException() {
        super();
    }
    public NeuronalDysfunctionException(String message) {
        super(message);
    }

    public NeuronalDysfunctionException(String message, Throwable cause) {
        super(message, cause);
    }
}
