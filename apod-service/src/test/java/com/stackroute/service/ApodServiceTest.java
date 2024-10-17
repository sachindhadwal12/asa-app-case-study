package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import com.stackroute.model.ApodResponse;

public class ApodServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ApodService apodService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        // Set up the values for nasaApiBaseUrl and nasaApiKey manually for testing
        ReflectionTestUtils.setField(apodService, "nasaApiBaseUrl", "https://api.nasa.gov/planetary/apod");
        ReflectionTestUtils.setField(apodService, "nasaApiKey", "77g2BvJPcmMeghQqD4mwCgWF96oVvsxRlf0HQoAJ");
    }

    @Test
    public void testFetchApod_Success() {
        ApodResponse mockResponse = new ApodResponse();
        mockResponse.setDate("2024-09-16");

        // Mock the actual URL correctly
        String url = "https://api.nasa.gov/planetary/apod?api_key=77g2BvJPcmMeghQqD4mwCgWF96oVvsxRlf0HQoAJ&date=2024-10-16";

        when(restTemplate.getForObject(url, ApodResponse.class)).thenReturn(mockResponse);

        ApodResponse response = apodService.fetchApod("2024-10-16");

        assertNotNull(response);  // Ensures the response is not null
        assertEquals("2024-09-16", response.getDate());  // Validates the date field in the response
        verify(restTemplate, times(1)).getForObject(url, ApodResponse.class);  // Verifies the call to RestTemplate
    }

    @Test
    public void testFetchApod_ClientError_NasaResponse() {
        String invalidDate = "2024-16-09";  // Invalid date
        String url = String.format("https://api.nasa.gov/planetary/apod?api_key=%s&date=%s",
                "77g2BvJPcmMeghQqD4mwCgWF96oVvsxRlf0HQoAJ", invalidDate);

        // Mock NASA's error response
        ApodResponse mockResponse = new ApodResponse();
        mockResponse.setExplanation("time data '2024-16-09' does not match format '%Y-%m-%d'");
        mockResponse.setService_version("v1");

        // Mock the RestTemplate to return this error response
        when(restTemplate.getForObject(url, ApodResponse.class)).thenReturn(mockResponse);

        // Call the service method
        ApodResponse response = apodService.fetchApod(invalidDate);

        // Assert that the response is not null
        assertNotNull(response);

        // Assert that the response contains the expected error message
        assertEquals("time data '2024-16-09' does not match format '%Y-%m-%d'", response.getExplanation());
        assertEquals("v1", response.getService_version());

        // Verify that the RestTemplate's getForObject method was called exactly once
        verify(restTemplate, times(1)).getForObject(url, ApodResponse.class);
    }
}
