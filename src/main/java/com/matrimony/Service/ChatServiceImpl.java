package com.matrimony.Service;



import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.matrimony.DTO.message.MessageRequest;
import com.matrimony.DTO.message.MessageResponse;
import com.matrimony.Model.ConnectionRequest;
import com.matrimony.Model.Message;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.ConnectionRequestStatus;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Repository.ConnectionRequestRepo;
import com.matrimony.Repository.MessageRepo;
import com.matrimony.Repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final MessageRepo messageRepository;
    private final ConnectionRequestRepo connectionRequestRepository;
    private final UserRepo userRepository;

    @Override
    @Transactional
    public MessageResponse sendMessage(Long connectionId, Long senderId, MessageRequest request) {
        if (request == null || request.content() == null || request.content().isBlank()) {
            throw new IllegalArgumentException("Message content cannot be empty");
        }

        ConnectionRequest connection = validateParticipant(connectionId, senderId);

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (sender.getActivity() != ActivityStatus.ACTIVE
                || sender.getStatus() != RegistrationStatus.APPROVED) {
            throw new IllegalStateException("Only approved and active users can send messages");
        }

        Message message = new Message();
        message.setConnection(connection);
        message.setSender(sender);
        message.setContent(request.content().trim());

        Message saved = messageRepository.save(message);
        return toResponseDTO(saved);
    }
    @Override
    @Transactional(readOnly = true)
    public List<MessageResponse> getMessages(Long connectionId, Long currentUserId) {
        validateParticipant(connectionId, currentUserId);

        return messageRepository.findByConnectionIdOrderBySentAtAsc(connectionId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private ConnectionRequest validateParticipant(Long connectionId, Long userId) {
        if (connectionId == null || userId == null) {
            throw new IllegalArgumentException("Connection ID and user ID are required");
        }

        ConnectionRequest connection = connectionRequestRepository.findById(connectionId)
                .orElseThrow(() -> new RuntimeException("Connection not found"));

       
        boolean isParticipant = connection.getSender().getId().equals(userId)
                || connection.getReceiver().getId().equals(userId);

        if (!isParticipant) {
            throw new RuntimeException("Unauthorized: You are not part of this connection");
        }

        if (connection.getStatus() != ConnectionRequestStatus.ACCEPTED) {
             throw new RuntimeException("Connection request is not accepted yet");
         }

        return connection;
    }

    private MessageResponse toResponseDTO(Message message) {
        return new MessageResponse(
                message.getId(),
                message.getConnection().getId(),
                message.getSender().getId(),
                message.getContent(),
                message.getSentAt()
        );
    }
}

