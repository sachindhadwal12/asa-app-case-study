package com.stackroute.service;

import com.stackroute.exception.AppException;
import com.stackroute.model.ApodResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ApodService {

    private static final Logger logger = LoggerFactory.getLogger(ApodService.class);

    @Value("${nasa.api.base-url}")
    private String nasaApiBaseUrl;

    @Value("${nasa.api.key}")
    private String nasaApiKey;

    @Autowired
    private RestTemplate restTemplate;

    public ApodResponse fetchApod(String date) {
        String url = String.format("%s?api_key=%s%s", nasaApiBaseUrl, nasaApiKey, 
                (date != null && !date.isEmpty()) ? "&date=" + date : "");
        
        try {
            logger.info("Fetching APOD data from NASA API for date: {}", date);
            return restTemplate.getForObject(url, ApodResponse.class);
        } catch (HttpClientErrorException e) {
            //logger.error("Client error while fetching APOD: {}", e.getStatusCode());
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Client error while fetching APOD: " + e.getMessage());
        } catch (HttpServerErrorException e) {
            //logger.error("Server error while fetching APOD: {}", e.getStatusCode());
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Server error while fetching APOD: " + e.getMessage());
        } catch (Exception e) {
            //logger.error("An error occurred while fetching APOD data: {}", e.getMessage());
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching APOD data: " + e.getMessage());
        }
    }
}
