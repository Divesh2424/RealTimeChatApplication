package com.realTimeApplication.chat.message.model;

public class Message {
    String _MessageId; //unique message id 
    String _SenderId; //who sent
    String _ReceiverId; //to whom
    String content; //text message
    String timeStamp; //when sent

    public Message() {
        //default constructor 
    }

    public Message(String messageId, String senderId, String receiverId, String content, String timeStamp) 
    {
        this._MessageId = messageId;
        this._SenderId = senderId;
        this._ReceiverId = receiverId;
        this.content = content;
        this.timeStamp = timeStamp;
    }

    //getter and setters 

    public String get_MessageId() {
        return _MessageId;
    }
    public void set_MessageId(String messageId) {
        _MessageId = messageId;
    }

    //SenderId
    public String get_SenderId() {
        return _SenderId;
    }
    public void set_SenderId(String senderId) {
        _SenderId = senderId;
    }

    //ReceiverId
    public String get_ReceiverId() {
        return _ReceiverId;
    }
    public void set_ReceiverId(String receiverId) {
        _ReceiverId = receiverId;
    }

    //content
    public String get_content() {
        return content;
    }
    public void set_content(String content) {
        this.content = content;
    }

    //timeStamp
    public String get_timeStamp() {
        return timeStamp;
    }
    public void set_timeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }
}


