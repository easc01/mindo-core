package com.mindolabs.mindo.core.auth.controller;

import com.mindolabs.mindo.core.auth.dto.LoginRequest;
import com.mindolabs.mindo.core.auth.dto.TokenResponse;
import com.mindolabs.mindo.core.auth.dto.SignUpRequest;
import com.mindolabs.mindo.core.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/users/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public TokenResponse login(@RequestBody @Valid LoginRequest body) {
        return authService.login(body);
    }

    @PostMapping("/sign-up")
    @ResponseStatus(HttpStatus.CREATED)
    public TokenResponse signup(@RequestBody @Valid SignUpRequest body) {
        return authService.signup(body);
    }
}
