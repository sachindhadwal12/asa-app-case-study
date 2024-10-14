package com.stackroute.service;

import com.stackroute.dto.UserAuth;
import com.stackroute.exception.AppException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    @Autowired
    private ObjectMapper objectMapper;

    // Read the topic name from application.yml
    @Value("${app.kafka.topic}")
    private String topic;

    public boolean registerUser(UserAuth userAuth) {
        try {
            String userAuthJson = objectMapper.writeValueAsString(userAuth);
            kafkaTemplate.send(topic, userAuthJson);
            this.logger.info("User registration message produced: {}", userAuthJson);
            return true;
        } catch (AppException e) {
            throw e; // Re-throw the AppException to preserve the original status code
        } catch (JsonProcessingException ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error converting UserAuth to JSON: " + ex.getMessage());
        } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }
}
