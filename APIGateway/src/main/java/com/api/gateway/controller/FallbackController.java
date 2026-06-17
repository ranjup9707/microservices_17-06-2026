package com.api.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class FallbackController
{
    @GetMapping("/student-fallback")
    public ResponseEntity<Map<String, Object>> studentFallback(){
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("success", false);
        response.put("message", "Student Service is temporarily unavailable");
        return new ResponseEntity<>(response, HttpStatus.SERVICE_UNAVAILABLE);
    }

    @GetMapping("/course-fallback")
    public ResponseEntity<Map<String, Object>> courseFallback(){
        Map<String, Object> response = new HashMap<String, Object>();
        response.put("success", false);
        response.put("message", "Course Service is temporarily unavailable");
        return new ResponseEntity<>(response, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
