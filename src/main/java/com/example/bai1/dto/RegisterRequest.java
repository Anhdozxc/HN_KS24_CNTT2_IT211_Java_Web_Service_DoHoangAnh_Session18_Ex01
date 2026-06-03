package com.example.bai1.dto;

import lombok.*;
import jakarta.validation.constraints.*;

/**
 * DTO cho yêu cầu đăng ký
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank(message = "Password không được để trống")
    @Size(min = 6, message = "Mật khẩu ít nhất 6 ký tự")
    private String password;

    private String phone;

    // Vai trò mặc định nếu không truyền là ROLE_USER
    private String role;
}

