package com.matrimony.DTO;
import jakarta.validation.constraints.NotBlank;
public record MessageRequest(@NotBlank(message = "Msg cannot be empty")
    String content) 
{}
