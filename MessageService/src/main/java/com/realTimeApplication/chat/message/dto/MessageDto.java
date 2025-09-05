package com.realTimeApplication.chat.message.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageDto {

    @JsonProperty("messageid")
    private String messageId;

    @JsonProperty("senderid")
    private String senderId;

    @JsonProperty("receiverid")
    private String receiverId;

    @JsonProperty("content")
    private String content;

    @JsonProperty("timestamp")
    private String timeStamp;

    private String senderName;
    private String receiverName;

    public MessageDto() {}

    public MessageDto(String messageId, String senderId, String receiverId, String content, String timeStamp) {
        this.messageId = messageId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
        this.timeStamp = timeStamp;
    }

    // getters and setters
    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getReceiverId() { return receiverId; }
    public void setReceiverId(String receiverId) { this.receiverId = receiverId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getTimeStamp() { return timeStamp; }
    public void setTimeStamp(String timeStamp) { this.timeStamp = timeStamp; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
}
