package com.realTimeApplication.chat.message.repositary;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.realTimeApplication.chat.message.model.Message;

public class MessageRowMapper implements RowMapper<Message> {

    @Override
    public Message mapRow(ResultSet rs, int rowNum) throws SQLException {

        if(rs == null) {
            return null;
        }

    String messageId = rs.getString("messageId");  
    String senderId = rs.getString("senderId"); 
    String receiverId = rs.getString("receiverId"); 
    String content = rs.getString("content"); 
    String timeStamp = rs.getString("timeStamp"); 
    return new Message(messageId, senderId, receiverId, content, timeStamp);

    }
}
