package com.example.student.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class APIResponse<T>
{
    private boolean success;
    private String message;
    private T data;
}
