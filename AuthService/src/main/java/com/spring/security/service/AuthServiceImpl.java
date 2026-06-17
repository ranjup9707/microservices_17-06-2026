package com.spring.security.service;

import com.spring.security.dto.AuthRequest;
import com.spring.security.dto.AuthResponse;
import com.spring.security.dto.RegisterRequest;
import com.spring.security.entity.User;
import com.spring.security.repository.UserRepository;
import com.spring.security.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import spring.security.service.AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    @Override
    public String register(RegisterRequest registerRequest)
    {
        if(userRepository.findByUsername(registerRequest.getUsername()).isPresent()){
            throw new RuntimeException("User already exists.");
        }
        User user = User.builder().username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole() == null ? "USER" : registerRequest.getRole())
                .build();
        userRepository.save(user);
        return "User Registered successfully";
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        try{
            authenticationManager.authenticate(
                    // UsernamePasswordAuthenticationToken class carries login credential
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            User user = userRepository.findByUsername(authRequest.getUsername()).orElseThrow(() ->
                    new RuntimeException("User not found"));
            String token = jwtService.generateToken(user);
            return new AuthResponse(token);
        }
        catch(Exception ex) {
            throw new RuntimeException("Invalid User");
        }
    }
}
