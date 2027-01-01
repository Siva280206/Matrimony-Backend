package com.matrimony.Controller;

import java.security.Principal;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;

import com.matrimony.DTO.message.MessageRequest;
import com.matrimony.DTO.message.MessageResponse;
import com.matrimony.Security.UserPrincipal;
import com.matrimony.Service.ChatService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    // Client sends to: /app/chat/{connectionId}
    @MessageMapping("/chat/{connectionId}")
    public void sendMessage(
            @DestinationVariable Long connectionId,
            @Payload MessageRequest request,
            Principal principal) {

        UserPrincipal currentUser = extractUserPrincipal(principal);

        // Saves to PostgreSQL and validates connection status & participants
        MessageResponse savedMessage = chatService.sendMessage(
                connectionId,
                currentUser.getId(),
                request
        );

        // Broadcasts to both users subscribed to: /topic/chat/{connectionId}
        messagingTemplate.convertAndSend(
                "/topic/chat/" + connectionId,
                savedMessage
        );
    }

    private UserPrincipal extractUserPrincipal(Principal principal) {
        if (principal instanceof UsernamePasswordAuthenticationToken auth
                && auth.getPrincipal() instanceof UserPrincipal userPrincipal) {
            return userPrincipal;
        }
        throw new IllegalStateException("WebSocket user is not authenticated");
    }
}
