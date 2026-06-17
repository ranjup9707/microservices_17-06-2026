package com.example.student.config;

import com.example.student.filter.JwtAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig
{

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity.csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/actuator/**").permitAll().anyRequest().authenticated())
                .exceptionHandling(ex ->
                        // Authentication Error
                        ex.authenticationEntryPoint((request, response,
                                                     authException) ->  {
                                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                                    response.setContentType("application/json");
                                    response.getWriter().write("""
                            {
                            "status": 401,
                            "message": "Invalid or Missing Token"
                            }
                            """);
                                })
                                .accessDeniedHandler((request, response,
                                                      accessDeniedException) -> {
                                    response.setStatus((HttpServletResponse.SC_FORBIDDEN));
                                    response.setContentType("application/json");
                                    response.getWriter().write("""
                                        {
                                        "status": 403,
                                        "message": "Access Denied"
                                        }
                                        """);
                                }))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class).build();
    }
}
