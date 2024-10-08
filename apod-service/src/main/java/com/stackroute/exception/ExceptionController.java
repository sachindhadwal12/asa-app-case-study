package com.stackroute.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.stackroute.response.AppResponse;

@RestControllerAdvice
public class ExceptionController {

    private final Logger log = LoggerFactory.getLogger(ExceptionController.class);

    // Handling AppException with proper logging and response
    @ExceptionHandler(AppException.class)
    public ResponseEntity<Object> handleAppException(AppException exception) {
        log.error("AppException occurred: {}", exception.getMessage());
        return AppResponse.generateResponse(exception.getMessage(), exception.getStatus(), null);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleAppException(MethodArgumentNotValidException exception) {
        log.error("AppException occurred: {}", exception.getMessage());
        return AppResponse.generateResponse(exception.getMessage(), HttpStatus.BAD_REQUEST, null);
    }
    

    // Handling all unexpected exceptions with internal server error and logging
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpectedExceptions(Exception ex) {
        log.error("Unexpected Exception occurred: {}", ex.getMessage(), ex);
        return AppResponse.generateResponse("An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR, null);
    }
}
