
package com.matrimony.Service;
import java.util.List;

import com.matrimony.DTO.message.MessageRequest;
import com.matrimony.DTO.message.MessageResponse;

public interface ChatService {
    public MessageResponse sendMessage(Long connectionId, Long senderId, MessageRequest request);
    public List<MessageResponse> getMessages(Long connectionId, Long currentUserId);
}
