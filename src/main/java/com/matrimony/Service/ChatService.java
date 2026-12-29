
package com.matrimony.Service;
import java.util.List;

import com.matrimony.DTO.MessageRequest;
import com.matrimony.DTO.MessageResponse;

public interface ChatService {
    public MessageResponse endMessage(Long connectionId, Long senderId, MessageRequest request);
    public List<MessageResponse> getMessages(Long connectionId, Long currentUserId);
}
