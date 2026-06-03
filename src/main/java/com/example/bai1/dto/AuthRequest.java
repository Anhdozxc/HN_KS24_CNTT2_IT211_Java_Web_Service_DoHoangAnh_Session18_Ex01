package com.example.bai1.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO cho yêu cầu đăng nhập
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank(message = "Password không được để trống")
    private String password;
}

