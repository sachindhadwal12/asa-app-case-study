package com.stackroute.exception;

import org.springframework.http.HttpStatus;

public class AppException extends RuntimeException {

	private static final long serialVersionUID = 1L;
    
    private final HttpStatus status;

    private Object[] arguments;

    public AppException(HttpStatus status) {
        this.status = status;
    }
    
    public AppException(HttpStatus status,String message) {
    	super(message);
        this.status = status;
    }

    public AppException(HttpStatus status, Throwable cause) {
        super(cause);
        this.status = status;
    }

    public AppException(HttpStatus status, String message,
        Throwable cause) {
        super(message, cause);
        this.status = status;
    }

    public AppException(HttpStatus status, Object[] arguments) {
        this.status = status;
        this.arguments = arguments;
    }

    public final HttpStatus getStatus() {
        return status;
    }

    public final Object[] getArguments() {
        return arguments;
    }
}