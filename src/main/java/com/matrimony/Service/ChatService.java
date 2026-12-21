
package com.matrimony.Service;

import java.util.List;

import org.springframework.context.annotation.Profile;

import com.matrimony.DTO.ConversationResponse;
import com.matrimony.DTO.MessageRequest;
import com.matrimony.DTO.MessageResponse;

@Profile("NextPhase")
public interface ChatService {

    MessageResponse sendMessage(
            MessageRequest request);

    List<MessageResponse> getConversation(
            Long conversationId);

    List<ConversationResponse> getMyConversations();
}
