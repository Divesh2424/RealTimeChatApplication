package com.realTimeApplication.chat.message.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realTimeApplication.chat.message.service.MessageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.realTimeApplication.chat.message.dto.MessageDto;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RequestMapping("/messages")
@RestController
public class MessageController {

    private final MessageService _MessageService;
    @Autowired
    MessageController(MessageService messageService) {
        this._MessageService = messageService;
    }

    @GetMapping(path = "/getallmessages")
    public List<MessageDto> getAllMessages() {
        return _MessageService.GetAllMessages();
    } 
    
    @GetMapping(path = "/{messageid}")
    public MessageDto getMessageById(@PathVariable("messageid") String messageId) {
       return _MessageService.GetMessageById(messageId);
    } 

    @PostMapping(path = "/message")
    public MessageDto AddMessage(@RequestBody MessageDto messageDto) {
        //TODO: process POST request
        
        return _MessageService.AddMessage(messageDto);
    }
    
}

