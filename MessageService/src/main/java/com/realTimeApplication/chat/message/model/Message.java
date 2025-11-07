package com.realTimeApplication.chat.message.model;

public class Message {
    String _MessageId; //unique message id 
    String _SenderId; //who sent
    String _ReceiverId; //to whom
    String _content; //text message
    String _timeStamp; //when sent

    public Message() {
        //default constructor 
    }

    public Message(String messageId, String senderId, String receiverId, String content, String timeStamp) 
    {
        this._MessageId = messageId;
        this._SenderId = senderId;
        this._ReceiverId = receiverId;
        this._content = content;
        this._timeStamp = timeStamp;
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
        return _content;
    }
    public void set_content(String content) {
        this._content = content;
    }

    //timeStamp
    public String get_timeStamp() {
        return _timeStamp;
    }
    public void set_timeStamp(String timeStamp) {
        this._timeStamp = timeStamp;
    }
}


