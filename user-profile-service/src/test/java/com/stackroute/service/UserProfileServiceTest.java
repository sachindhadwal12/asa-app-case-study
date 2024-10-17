package com.stackroute.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;

import com.stackroute.dto.UserAuth;
import com.stackroute.exception.AppException;
import com.stackroute.model.UserProfile;
import com.stackroute.repository.UserProfileRepository;

class UserProfileServiceTest {

    @Mock
    private UserProfileRepository userProfileRepository;

    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private UserProfileService userProfileService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser_Success() {
        UserProfile userProfile = new UserProfile();
        userProfile.setEmail("john.doe@example.com");
        userProfile.setPassword("password123");

        when(userProfileRepository.findByEmail("john.doe@example.com")).thenReturn(Optional.empty());
        when(userProfileRepository.save(userProfile)).thenReturn(userProfile);
        when(kafkaProducerService.registerUser(any(UserAuth.class))).thenReturn(true);

        UserProfile savedProfile = userProfileService.registerUser(userProfile);

        assertNotNull(savedProfile);
        assertEquals("john.doe@example.com", savedProfile.getEmail());
        verify(userProfileRepository, times(1)).save(userProfile);
        verify(kafkaProducerService, times(1)).registerUser(any(UserAuth.class));
    }

    @Test
    void testRegisterUser_EmailAlreadyExists() {
        UserProfile userProfile = new UserProfile();
        userProfile.setEmail("john.doe@example.com");

        when(userProfileRepository.findByEmail("john.doe@example.com"))
                .thenReturn(Optional.of(userProfile));

        AppException exception = assertThrows(AppException.class, () -> userProfileService.registerUser(userProfile));

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());
        assertEquals("Email already exists", exception.getMessage());
    }

    @Test
    void testRegisterUser_KafkaFailure() {
        UserProfile userProfile = new UserProfile();
        userProfile.setEmail("john.doe@example.com");

        when(userProfileRepository.findByEmail("john.doe@example.com")).thenReturn(Optional.empty());
        when(kafkaProducerService.registerUser(any(UserAuth.class))).thenThrow(new AppException(HttpStatus.INTERNAL_SERVER_ERROR, "Kafka Error"));

        AppException exception = assertThrows(AppException.class, () -> userProfileService.registerUser(userProfile));

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());
        assertEquals("Kafka Error", exception.getMessage());
        verify(userProfileRepository, never()).save(any(UserProfile.class));
    }
}
