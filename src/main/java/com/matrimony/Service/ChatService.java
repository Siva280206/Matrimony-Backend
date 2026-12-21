
package com.matrimony.Service;

import java.util.List;

import com.matrimony.DTO.ConversationResponse;
import com.matrimony.DTO.MessageRequest;
import com.matrimony.DTO.MessageResponse;

public interface ChatService {

    MessageResponse sendMessage(
            MessageRequest request);

    List<MessageResponse> getConversation(
            Long conversationId);

    List<ConversationResponse> getMyConversations();
}
