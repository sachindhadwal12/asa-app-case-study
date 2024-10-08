package com.stackroute.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.exception.AppException;
import com.stackroute.response.AppResponse;
import com.stackroute.service.ApodService;

@RestController
@RequestMapping("/api/apod")
public class ApodController {

	@Autowired
    private ApodService apodService;

    @GetMapping
    public ResponseEntity<?> getApod(@RequestParam(defaultValue = "${yesterday.date}") String date) {
        try {
            LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (Exception e) {
            throw new AppException(HttpStatus.BAD_REQUEST, "Invalid date format. Please use yyyy-MM-dd.");
        }
        return AppResponse.generateResponse("Successfully retrieved data!", HttpStatus.OK, apodService.fetchApod(date));
    }
}