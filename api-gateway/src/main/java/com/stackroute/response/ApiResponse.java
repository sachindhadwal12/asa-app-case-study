package com.stackroute.response;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Data;

@Data
//@Builder
public class ApiResponse {
    private String message;
    private HttpStatus status;
    private Object data;
}