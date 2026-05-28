package com.example.mail.dto;

import lombok.Data;

@Data
public class UserDto {
    private Long userId;
//    private String name;
    private String firstName;
    private String lastName;
    private String email;
}