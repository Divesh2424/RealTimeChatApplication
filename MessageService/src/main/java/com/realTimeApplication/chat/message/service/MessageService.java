package com.realTimeApplication.chat.message.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.realTimeApplication.chat.message.dto.MessageDto;
import com.realTimeApplication.chat.message.model.Message;
import com.realTimeApplication.chat.message.irepositary.iMessageRepository;

import java.util.*;

@Service(value = "MessageService")
public class MessageService {
    
    private final iMessageRepository _MessageRepository;
    private final ModelMapper _ModelMapper;
    private final RestClient _UserRestClient;

    @Autowired
    public MessageService(iMessageRepository messageRepository, 
                          ModelMapper modelMapper,
                          RestClient.Builder restClientBuilder) {
        this._MessageRepository = messageRepository;
        this._ModelMapper = modelMapper;

        // Base URL of User Service
        _UserRestClient = restClientBuilder
                .baseUrl("http://localhost:8080/users")
                .build();
    }

    // ✅ Get all messages and enrich with usernames
    public List<MessageDto> GetAllMessages() {
        List<Message> messages = _MessageRepository.GetAllMessages();
        List<MessageDto> messageDtos = new ArrayList<>();
        for (Message m : messages) {
            MessageDto dto = _ModelMapper.map(m, MessageDto.class);

            String senderName = GetUserNameSafe(dto.get_SenderId());
            String receiverName = GetUserNameSafe(dto.get_ReceiverId());

            dto.setsenderName(senderName);
            dto.setreceiverName(receiverName);

            messageDtos.add(dto);
        }
        return messageDtos;
    }

    // ✅ Get single message and enrich with usernames
    public MessageDto GetMessageById(String messageId) {
        Message m = _MessageRepository.GetMessageById(messageId);
        MessageDto dto = _ModelMapper.map(m, MessageDto.class);

        String senderName = GetUserNameSafe(m.get_SenderId());
        String receiverName = GetUserNameSafe(m.get_ReceiverId());

        dto.setsenderName(senderName);
        dto.setreceiverName(receiverName);

        return dto;
    }

    // ✅ Add new message
    public MessageDto AddMessage(MessageDto messageDto) {
        Message message = _ModelMapper.map(messageDto, Message.class);
        _MessageRepository.AddMessage(message);
        return messageDto;
    }

    // 🔹 Helper: fetch username safely from User Service
    private String GetUserNameSafe(String userId) {
        try {
            return _UserRestClient.get()
                    .uri("/username/{userId}", userId)
                    .retrieve()
                    .body(String.class);
        } catch (Exception ex) {
            return "Unknown"; // fallback if User Service is down or user not found
        }
    }
}
