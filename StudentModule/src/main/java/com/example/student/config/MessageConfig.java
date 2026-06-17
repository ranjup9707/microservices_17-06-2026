package com.example.student.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@RefreshScope
public class MessageConfig
{
    @Value("${message.text}")
    private String message;

    public String getMessage() {
        return message;
    }
}
