package com.stackroute.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.stackroute.exception.AppException;
import com.stackroute.model.UserProfile;
import com.stackroute.service.UserProfileService;

@WebMvcTest(UserProfileController.class)
public class UserProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserProfileService userProfileService;

    @Test
    public void testRegisterUser_Success() throws Exception {
        // Mock input data
        UserProfile userProfile = new UserProfile();
        userProfile.setFirstName("John");
        userProfile.setLastName("Doe");
        userProfile.setEmail("john.doe@example.com");
        userProfile.setPassword("password123");

        // Mocking service behavior
        when(userProfileService.registerUser(Mockito.any(UserProfile.class)))
                .thenReturn(userProfile);

        String requestBody = "{ \"firstName\": \"John\", \"lastName\": \"Doe\", \"email\": \"john.doe@example.com\", \"password\": \"password123\" }";

        mockMvc.perform(MockMvcRequestBuilders.post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Successfully saved data!"))
                .andExpect(jsonPath("$.data.email").value("john.doe@example.com"));
    }

    @Test
    public void testRegisterUser_Conflict() throws Exception {
        // Mock input data
        UserProfile userProfile = new UserProfile();
        userProfile.setFirstName("John");
        userProfile.setLastName("Doe");
        userProfile.setEmail("john.doe@example.com");
        userProfile.setPassword("password123");

        // Mocking service behavior to throw an AppException
        when(userProfileService.registerUser(Mockito.any(UserProfile.class)))
                .thenThrow(new AppException(HttpStatus.CONFLICT, "Email already exists"));

        String requestBody = "{ \"firstName\": \"John\", \"lastName\": \"Doe\", \"email\": \"john.doe@example.com\", \"password\": \"password123\" }";

        mockMvc.perform(MockMvcRequestBuilders.post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Email already exists"));
    }

    @Test
    public void testRegisterUser_InternalServerError() throws Exception {
        String requestBody = "{ \"firstName\": \"John\", \"lastName\": \"Doe\", \"email\": \"john.doe@example.com\", \"password\": \"password123\" }";

        // Mocking service behavior to throw an unknown exception
        when(userProfileService.registerUser(Mockito.any(UserProfile.class)))
                .thenThrow(new RuntimeException("Some internal error"));

        mockMvc.perform(MockMvcRequestBuilders.post("/api/user/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("Some internal error"));
    }
}
