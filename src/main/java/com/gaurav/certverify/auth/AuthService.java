package com.gaurav.certverify.auth;

import com.gaurav.certverify.organizer.Organizer;
import com.gaurav.certverify.organizer.OrganizerRepository;
import com.gaurav.certverify.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service

public class AuthService {

    private final OrganizerRepository organizerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(OrganizerRepository organizerRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.organizerRepository = organizerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    public RegisterResponse register(RegisterRequest request) {
      String email = request.getEmail().trim().toLowerCase();

      if(organizerRepository.existsByEmail(email)){
         throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists");
      }
        Organizer organ = new Organizer();
      organ.setName(request.getName().trim());
      organ.setEmail(email);
      organ.setPasswordHash(passwordEncoder.encode(request.getPassword()));

      Organizer saved = organizerRepository.save(organ);
      return new RegisterResponse(saved.getId(), saved.getName(), saved.getEmail());
    }

    public LoginResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        Organizer organizer = organizerRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), organizer.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(organizer.getEmail());

        return new LoginResponse(token, organizer.getName(), organizer.getEmail());
    }
}