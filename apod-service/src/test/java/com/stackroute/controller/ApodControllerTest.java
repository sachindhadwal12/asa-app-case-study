package com.stackroute.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.stackroute.exception.AppException;
import com.stackroute.exception.ExceptionController;
import com.stackroute.model.ApodResponse;
import com.stackroute.service.ApodService;

public class ApodControllerTest {

	@Mock
    private ApodService apodService;

    @InjectMocks
    private ApodController apodController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        MockMvcBuilders.standaloneSetup(apodController)
                .setControllerAdvice(new ExceptionController()) // handle exceptions
                .build();
    }

    @Test
    public void testGetApod_Success() throws Exception {
        ApodResponse apodResponse = new ApodResponse();
        apodResponse.setDate("2024-10-17");

        when(apodService.fetchApod("2024-10-17")).thenReturn(apodResponse);

        ResponseEntity<?> response = apodController.getApod("2024-10-17");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Successfully retrieved data!", ((String) ((Map<?, ?>) response.getBody()).get("message")));

        verify(apodService, times(1)).fetchApod("2024-10-17");
    }

    @Test
    public void testGetApod_InvalidDate() {
        AppException exception = assertThrows(AppException.class, () -> {
            apodController.getApod("invalid-date");
        });

        assertEquals("Invalid date format. Please use yyyy-MM-dd.", exception.getMessage());
        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }
}
