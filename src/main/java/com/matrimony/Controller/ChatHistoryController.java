package com.matrimony.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matrimony.DTO.message.MessageResponse;
import com.matrimony.Security.Util.SecurityUtil;
import com.matrimony.Service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatHistoryController {

    private final ChatService chatService;
    private final SecurityUtil securityUtil;
    
    @GetMapping("/{connectionId}/messages")
    public ResponseEntity<List<MessageResponse>> getChatHistory(
            @PathVariable Long connectionId) {

        Long currentUserId=securityUtil.getUserId();
        
        return ResponseEntity.ok(
                chatService.getMessages(connectionId, currentUserId)
        );
    }
}

