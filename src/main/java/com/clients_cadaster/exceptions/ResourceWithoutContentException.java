package com.clients_cadaster.exceptions;

public class ResourceWithoutContentException extends RuntimeException {
    public ResourceWithoutContentException(String message) {
        super(message);
    }

    public ResourceWithoutContentException() {
    }
}
