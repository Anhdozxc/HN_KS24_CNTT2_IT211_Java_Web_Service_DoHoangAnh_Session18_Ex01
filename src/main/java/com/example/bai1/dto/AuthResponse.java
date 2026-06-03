package com.example.bai1.dto;

import lombok.*;

/**
 * DTO phản hồi chứa token
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;
    private String tokenType = "Bearer";
}

