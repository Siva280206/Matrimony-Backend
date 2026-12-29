package com.matrimony.DTO;

import java.time.LocalDateTime;

public record MessageResponse (
    Long id,
    Long connectionId,
    Long senderId,
    String content,
    LocalDateTime createdAt    
) {}
