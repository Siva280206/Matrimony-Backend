package com.matrimony.DTO.connection;

import java.time.LocalDateTime;

import com.matrimony.Model.Enum.ConnectionRequestStatus;

public record ConnectionRequestResponse(
        Long id,
        Long senderId,
        Long receiverId,
        ConnectionRequestStatus status,
        LocalDateTime createdAt
)
{}