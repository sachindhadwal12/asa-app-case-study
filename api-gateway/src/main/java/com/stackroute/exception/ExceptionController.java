package com.stackroute.exception;

import java.net.ConnectException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.support.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.stackroute.response.AppResponse;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;

@RestControllerAdvice
public class ExceptionController {

    private final Logger log = LoggerFactory.getLogger(ExceptionController.class);

    // Generic method for logging and generating responses
    private ResponseEntity<Object> buildErrorResponse(String message, HttpStatus status, Throwable exception) {
        if (exception != null) {
            log.error("{}: {}", status, exception.getMessage(), exception);
        } else {
            log.error("{}: {}", status, message);
        }
        return AppResponse.generateResponse(message, status, null);
    }

    // Handling AppException with proper logging and response
    @ExceptionHandler(AppException.class)
    public ResponseEntity<Object> handleAppException(AppException exception) {
        return buildErrorResponse(exception.getMessage(), exception.getStatus(), exception);
    }

    // Handling JWT SignatureException (Unauthorized access)
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Object> handleSignatureException(SignatureException exception) {
        return buildErrorResponse("Unauthorized access attempted", HttpStatus.UNAUTHORIZED, exception);
    }

    // Handling ExpiredJwtException (Token expired)
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Object> handleExpiredJwtException(ExpiredJwtException exception) {
        return buildErrorResponse("Token expired", HttpStatus.FORBIDDEN, exception);
    }

    // Handling validation exceptions
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        return buildErrorResponse("Validation failed", HttpStatus.BAD_REQUEST, exception);
    }

    // Handling NotFoundException from the gateway
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFoundException(NotFoundException exception) {
        return buildErrorResponse("Service is down or unavailable. Please try after sometime", HttpStatus.SERVICE_UNAVAILABLE, exception);
    }

    // Handling ConnectException (e.g., service is down or unavailable)
    @ExceptionHandler(ConnectException.class)
    public ResponseEntity<Object> handleConnectException(ConnectException exception) {
        return buildErrorResponse("Service Unavailable", HttpStatus.SERVICE_UNAVAILABLE, exception);
    }

    // Catch-all for any unexpected exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        return buildErrorResponse("An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR, ex);
    }
    
}
