package com.realTimeApplication.chat.message.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageDto {

    @JsonProperty("messageid")
    private String _MessageId;

    @JsonProperty("senderid")
    private String _SenderId;

    @JsonProperty("receiverid")
    private String _ReceiverId;

    @JsonProperty("content")
    private String _content;

    @JsonProperty("timestamp")
    private String _timeStamp;

    private String senderName;
    private String receiverName;

    public MessageDto() {}

    public MessageDto(String messageId, String senderId, String receiverId, String content, String timeStamp) {
        this._MessageId = messageId;
        this._SenderId = senderId;
        this._ReceiverId = receiverId;
        this._content = content;
        this._timeStamp = timeStamp;
    }

    // getters and setters
    public String get_MessageId() { return _MessageId; }
    public void set_MessageId(String messageId) { this._MessageId = messageId; }

    public String get_SenderId() { return _SenderId; }
    public void set_SenderId(String senderId) { this._SenderId = senderId; }

    public String get_ReceiverId() { return _ReceiverId; }
    public void set_ReceiverId(String receiverId) { this._ReceiverId = receiverId; }

    public String get_content() { return _content; }
    public void set_content(String content) { this._content = content; }

    public String get_timeStamp() { return _timeStamp; }
    public void set_timeStamp(String timeStamp) { this._timeStamp = timeStamp; }

    public String getsenderName() { return senderName; }
    public void setsenderName(String senderName) { this.senderName = senderName; }

    public String getreceiverName() { return receiverName; }
    public void setreceiverName(String receiverName) { this.receiverName = receiverName; }
}
