package com.stackroute.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stackroute.model.ApodResponse;
import com.stackroute.service.ApodService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/apod")
public class ApodController {

	@Autowired
    private ApodService apodService;

    @GetMapping
    public ApodResponse getApod(@RequestParam(value = "date", defaultValue = "${yesterday.date}") String date) {
        // Validate date format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try {
            LocalDate.parse(date, formatter);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd.");
        }

        return apodService.fetchApod(date);
    }
}