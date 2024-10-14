package com.stackroute.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserAuth;

@Service
public class KafkaConsumerService {

    @Autowired
    private AuthService authService;

    private Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void registerUser(UserAuth userAuth) {
        try {
            logger.info("Consumed UserAuth message from Kafka: {}", userAuth);
            authService.registerUser(userAuth);
        } catch (AppException e) {
            throw e;
        } catch (Exception ex) {
            throw new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Error during user registration via consumer: " + ex.getMessage());
        }
    }
}
