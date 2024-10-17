package com.stackroute.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserAuth;
import com.stackroute.service.AuthService;

class AuthControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    private UserAuth validUserAuth;
    private UserAuth invalidUserAuth;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        validUserAuth = new UserAuth();
        validUserAuth.setEmail("test@test.com");
        validUserAuth.setPassword("validPassword");

        invalidUserAuth = new UserAuth();
        invalidUserAuth.setEmail("wrong@test.com");
        invalidUserAuth.setPassword("wrongPassword");
    }

    @Test
    void loginUser_shouldReturnOkStatus_whenCredentialsAreValid() throws Exception {
        // Arrange
        String expectedToken = "validToken";
        when(authService.loginUser(anyString(), anyString())).thenReturn(expectedToken);

        // Act
        ResponseEntity<?> response = authController.loginUser(validUserAuth);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        verify(authService, times(1)).loginUser(validUserAuth.getEmail(), validUserAuth.getPassword());
    }

    @Test
    void loginUser_shouldThrowAppException_whenCredentialsAreInvalid() throws Exception {
        // Arrange
        when(authService.loginUser(invalidUserAuth.getEmail(), invalidUserAuth.getPassword()))
            .thenThrow(new AppException(HttpStatus.NOT_FOUND, "User not found"));

        // Act & Assert
        AppException thrown = assertThrows(AppException.class, () -> {
            authController.loginUser(invalidUserAuth);
        });

        assertEquals(HttpStatus.NOT_FOUND, thrown.getStatus());
        verify(authService, times(1)).loginUser(invalidUserAuth.getEmail(), invalidUserAuth.getPassword());
    }
}
