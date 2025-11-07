package com.realTimeApplication.chat.message.repositary;

import java.util.*;

import com.realTimeApplication.chat.message.irepositary.iMessageRepository;
import com.realTimeApplication.chat.message.model.Message;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
 
@Repository(value = "MessageRepository")
public class MessageRepository implements iMessageRepository{

    JdbcTemplate _JdbcTemplate;

    @Autowired
    MessageRepository(JdbcTemplate jdbcTemplate)
    {
        this._JdbcTemplate = jdbcTemplate; 
    }

    @Override
    public List<Message> GetAllMessages()
    {
        List<Message> messages;
        String sql="select * from message";
        try {
            
            messages = _JdbcTemplate.query(sql, new MessageRowMapper());
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error fetching messages: " + e.getMessage());
            return null;
        }
        return messages;
    }
    @Override
    public Message GetMessageById(String messageId) {
        String sql = "select * from message where messageId = ?";
        try {
            Message m = _JdbcTemplate.queryForObject(sql, new MessageRowMapper(), messageId);
            return m;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error fetching message for message id : " + messageId + " , " + e.getMessage());
        }
        return null;
    }

    @Override
    public Message AddMessage(Message message) {
        int count = GetMessageCount();
        String messageId = "m" + (count + 1);
        message.set_MessageId(messageId);

        try
        {
            String sql = "insert into message (messageId, senderId, receiverId, content) values (?,?,?,?)";
        _JdbcTemplate.update(sql, 
        message.get_MessageId(),
        message.get_SenderId(),
        message.get_ReceiverId(),
        message.get_content());
        // message.get_timeStamp());
        }
        catch(Exception e)
        {
            e.getMessage();
            throw e;
        }

        return message;
    }

    int GetMessageCount() {
        String sql = "select count(*) from message";
        return _JdbcTemplate.queryForObject(sql, Integer.class);
    }

}
