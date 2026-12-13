package com.taskmanager.service;

import com.taskmanager.dto.request.LoginRequestDto;
import com.taskmanager.dto.response.LoginResponseDto;
import com.taskmanager.security.CustomUserDetails;
import com.taskmanager.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public LoginResponseDto login(LoginRequestDto request) {

        String email = request.getEmail().trim().toLowerCase();

        Authentication authentication =
                authenticationManager.authenticate(
                        UsernamePasswordAuthenticationToken.unauthenticated(
                                email,
                                request.getPassword()
                        )
                );

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        String accessToken =
                jwtService.generateToken(userDetails);

        return new LoginResponseDto(
                userDetails.getUserId(),
                userDetails.getUsername(),
                accessToken,
                "Bearer",
                jwtService.getExpirationMs() / 1000,
                "Login successful"
        );
    }
}
