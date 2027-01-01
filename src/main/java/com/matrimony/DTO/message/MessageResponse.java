package com.matrimony.DTO.message;

import java.time.LocalDateTime;

public record MessageResponse (
    Long id,
    Long connectionId,
    Long senderId,
    String content,
    LocalDateTime createdAt    
) {}
