package com.matrimony.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matrimony.DTO.Connection.ConnectionRequestResponse;
import com.matrimony.Model.ConnectionRequest;
import com.matrimony.Service.ConnectionRequestService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/connections/requests")
@RequiredArgsConstructor
public class ConnectionRequestController {

    private final ConnectionRequestService connectionRequestService;

    @PostMapping("/{receiverId}")
    public ResponseEntity<ConnectionRequestResponse> sendRequest(
            @PathVariable Long receiverId) {

        ConnectionRequest request =
                connectionRequestService.sendRequest(receiverId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(request));
    }

    @PatchMapping("/{senderId}/accept")
    public ResponseEntity<ConnectionRequestResponse> acceptRequest(
            @PathVariable Long senderId) {

        ConnectionRequest request =
                connectionRequestService.acceptRequest(senderId);

        return ResponseEntity.ok(toResponse(request));
    }

    @PatchMapping("/{senderId}/reject")
    public ResponseEntity<ConnectionRequestResponse> rejectRequest(
            @PathVariable Long senderId) {

        ConnectionRequest request =
                connectionRequestService.rejectRequest(senderId);

        return ResponseEntity.ok(toResponse(request));
    }

    private ConnectionRequestResponse toResponse(
            ConnectionRequest request) {

        return new ConnectionRequestResponse(
                request.getId(),
                request.getSender().getId(),
                request.getReceiver().getId(),
                request.getStatus(),
                request.getCreatedAt()
        );
    }
}