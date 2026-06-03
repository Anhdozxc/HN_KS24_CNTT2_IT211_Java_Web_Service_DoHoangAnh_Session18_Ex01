package com.example.bai1.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity User: lưu thông tin người dùng
 * Các trường: id, phone, password, email, role
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    // Khóa chính tự sinh
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Số điện thoại
    @Column(length = 20)
    private String phone;

    // Mật khẩu (đã mã hóa bằng BCrypt trước khi lưu)
    @Column(nullable = false)
    private String password;

    // Email dùng để đăng nhập, bắt buộc và phải duy nhất
    @Column(nullable = false, unique = true)
    private String email;

    // Vai trò: ROLE_USER, ROLE_STAFF, ROLE_ADMIN
    @Column(nullable = false)
    private String role;

}

