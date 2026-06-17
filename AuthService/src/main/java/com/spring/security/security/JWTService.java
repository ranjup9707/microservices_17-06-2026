package com.spring.security.security;

import com.spring.security.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Service
public class JWTService
{
    private static final String SECRET_KEY = "mySuperSecretKeyForJwtAuthentication123456";

    private final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public String generateToken(User user){
        // Jwts.builder() -> Build JWT
        // subject -> logged in user
        // issuedAt() -> When token generated
        // expiration -> 1000ms * 60sec * 60min = 1hour
        // signWith() -> Create signature. Protect from tampering
        // compact() -> Convert JWT to String
        return Jwts.builder().subject(user.getUsername())
                .claim("role", user.getRole()).issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(key).compact();
    }

    public boolean isTokenValid(String token, String username){
        String extractUsername = extractUsername(token);
        return extractUsername.equals(username) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }

    private <T> T extractClaim(String token, Function<Claims, T> resolver) {
        Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
