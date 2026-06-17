package spring.security.service;

import com.spring.security.dto.AuthRequest;
import com.spring.security.dto.AuthResponse;
import com.spring.security.dto.RegisterRequest;

public interface AuthService
{
    String register(RegisterRequest registerRequest);

    AuthResponse login(AuthRequest authRequest);
}
