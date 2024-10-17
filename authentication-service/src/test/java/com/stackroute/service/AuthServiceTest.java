package com.stackroute.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserAuth;
import com.stackroute.repository.UserRepository;
import com.stackroute.security.JwtTokenUtil;

class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtTokenUtil jwtTokenUtil;

    @InjectMocks
    private AuthService authService;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private UserAuth userAuth;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        userAuth = new UserAuth();
        userAuth.setEmail("test@test.com");
        userAuth.setPassword(passwordEncoder.encode("password"));
    }

    @Test
    void loginUser_shouldReturnToken_whenCredentialsAreValid() throws Exception {
        // Arrange
        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(userAuth));
        when(jwtTokenUtil.generateToken("test@test.com")).thenReturn("mockToken");

        // Act
        String token = authService.loginUser("test@test.com", "password");

        // Assert
        assertEquals("mockToken", token);
        verify(userRepository, times(1)).findByEmail("test@test.com");
    }

    @Test
    void loginUser_shouldThrowException_whenUserNotFound() {
        // Arrange
        when(userRepository.findByEmail("unknown@test.com")).thenReturn(Optional.empty());

        // Act & Assert
        AppException exception = assertThrows(AppException.class, () -> {
            authService.loginUser("unknown@test.com", "password");
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
    }
    
    @Test
    void registerUser_shouldThrowConflictException_whenEmailExists() throws Exception {
        // Arrange
        when(userRepository.findByEmail(userAuth.getEmail())).thenReturn(Optional.of(userAuth));

        // Act & Assert
        AppException exception = assertThrows(AppException.class, () -> {
            authService.registerUser(userAuth);
        });

        assertEquals(HttpStatus.CONFLICT, exception.getStatus());
    }

    @Test
    void registerUser_shouldReturnSuccessMessage_whenUserIsRegistered() throws Exception {
        // Arrange
        when(userRepository.findByEmail(userAuth.getEmail())).thenReturn(Optional.empty());

        // Act
        String response = authService.registerUser(userAuth);

        // Assert
        assertEquals("User registered successfully!", response);
        verify(userRepository, times(1)).save(userAuth);
    }
}
