package com.gaurav.certverify.auth;

import com.gaurav.certverify.organizer.OrganizerRepository;
import com.gaurav.certverify.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthService {
    public RegisterResponse register(@Valid RegisterRequest request) {
        return null;
    }

    public LoginResponse login(@Valid LoginRequest request) {
        return null;
    }
    private final OrganizerRepository organizerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(OrganizerRepository organizerRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.organizerRepository = organizerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
}