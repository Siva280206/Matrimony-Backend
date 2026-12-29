package com.matrimony.DTO.Connection;

import java.time.LocalDateTime;

import com.matrimony.Model.ConnectionRequestStatus;

public record ConnectionRequestResponse(
        Long id,
        Long senderId,
        Long receiverId,
        ConnectionRequestStatus status,
        LocalDateTime createdAt
) {}