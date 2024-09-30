package com.stackroute.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import com.stackroute.response.ApiResponse;

import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CustomException.class)
	public Mono<ApiResponse> handleCustomException(ServerWebExchange exchange, CustomException ex) {
	    ApiResponse apiResponse = new ApiResponse();
	    apiResponse.setMessage(ex.getMessage());
	    apiResponse.setStatus(ex.getStatus());
	    apiResponse.setData(ex.getData());
	    return Mono.just(apiResponse);
	}
	
    @ExceptionHandler(Exception.class)
    public Mono<ApiResponse> handleException(ServerWebExchange exchange, Exception ex) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage(ex.getMessage());
        apiResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        return Mono.just(apiResponse);
    }

    // Add more specific exception handlers as needed
}
