package com.stackroute.dto;

import lombok.Data;

@Data
public class UserProfileDto {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
}