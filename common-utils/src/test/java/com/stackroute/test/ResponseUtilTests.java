package com.stackroute.test;

import java.util.HashMap;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.stackroute.ResponseUtil;

class ResponseUtilTests {

    @Test
    void testGenerateResponse() {
        // Actual testing code here
        ResponseEntity<Object> response = ResponseUtil.generateResponse("Success", HttpStatus.OK, "Test Data");
        assert response.getStatusCode().value() == 200;
        assert response.getBody().getClass().equals(HashMap.class);
    }
}