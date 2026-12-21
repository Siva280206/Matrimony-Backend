
package com.matrimony.Controller;

import com.matrimony.DTO.MessageRequest;
import com.matrimony.DTO.MessageResponse;
import com.matrimony.DTO.ConversationResponse;
import com.matrimony.Service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController // Disabled for Phase 1; ChatService will be implemented in the next phase
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Send Message
    @PostMapping("/send")
    public ResponseEntity<MessageResponse> sendMessage(
            @RequestBody MessageRequest request) {

        return ResponseEntity.ok(
                chatService.sendMessage(request));
    }

    // Get Conversation Messages
    @GetMapping("/{conversationId}")
    public ResponseEntity<List<MessageResponse>>
            getConversation(
                    @PathVariable Long conversationId) {

        return ResponseEntity.ok(
                chatService.getConversation(conversationId));
    }

    // Get All Conversations of Logged-in User
    @GetMapping("/conversations")
    public ResponseEntity<List<ConversationResponse>>
            getMyConversations() {

        return ResponseEntity.ok(
                chatService.getMyConversations());
    }
}
