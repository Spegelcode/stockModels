package com.stockmodels.controller;
import com.stockmodels.dto.LoginRequest;
import com.stockmodels.dto.LoginResponse;
import com.stockmodels.security.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        if (request.getUsername().equals("admin") && request.getPassword().equals("admin")) {
            String token = jwtService.generateToken("admin", "ROLE_ADMIN");
            return new LoginResponse(token);
        }

        if (request.getUsername().equals("user") && request.getPassword().equals("password")) {
            String token = jwtService.generateToken("user", "ROLE_USER");
            return new LoginResponse(token);
        }

        throw new RuntimeException("Invalid username or password");
    }
}
