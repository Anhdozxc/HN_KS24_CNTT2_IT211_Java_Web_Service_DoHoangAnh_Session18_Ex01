package com.example.bai1.controller;

import com.example.bai1.dto.AuthRequest;
import com.example.bai1.dto.AuthResponse;
import com.example.bai1.dto.RegisterRequest;
import com.example.bai1.model.User;
import com.example.bai1.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller xử lý đăng ký và đăng nhập
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST /api/auth/register: đăng ký tài khoản mới
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        // Thiết lập role mặc định nếu không truyền
        if (req.getRole() == null) req.setRole("ROLE_USER");
        User user = authService.register(req);
        return ResponseEntity.ok("Đăng ký thành công: " + user.getEmail());
    }

    // POST /api/auth/login: đăng nhập trả về access token
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
        String token = authService.login(req.getEmail(), req.getPassword());
        // Trả về access token với kiểu Bearer
        return ResponseEntity.ok(new AuthResponse(token, "Bearer"));
    }
}


