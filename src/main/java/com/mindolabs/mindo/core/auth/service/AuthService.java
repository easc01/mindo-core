package com.mindolabs.mindo.core.auth.service;

import com.mindolabs.mindo.core.auth.dto.LoginRequest;
import com.mindolabs.mindo.core.auth.dto.TokenResponse;
import com.mindolabs.mindo.core.auth.dto.SignUpRequest;
import com.mindolabs.mindo.core.common.exception.BadRequestException;
import com.mindolabs.mindo.core.common.exception.UnauthorizedException;
import com.mindolabs.mindo.core.user.dto.CreateUserDTO;
import com.mindolabs.mindo.core.user.dto.UserDataDTO;
import com.mindolabs.mindo.core.user.model.User;
import com.mindolabs.mindo.core.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final JWTService jwtService;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder, JWTService jwtService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public TokenResponse login(LoginRequest loginRequest) {
        User user = userService.findByEmail(loginRequest.getEmail());

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPwdHash())) {
            throw new UnauthorizedException("email or password is incorrect");
        }

        return TokenResponse.builder()
                .token(jwtService.generateToken(user.getId().toHexString()))
                .build();
    }

    public TokenResponse signup(SignUpRequest data) {
        CreateUserDTO user = CreateUserDTO.builder()
                .name(data.getName())
                .email(data.getEmail())
                .roles(List.of("ROLE_USER"))
                .build();

        UserDataDTO userData = this.userService.addUser(user);
        return TokenResponse.builder()
                .token(jwtService.generateToken(userData.getId()))
                .build();
    }
}
