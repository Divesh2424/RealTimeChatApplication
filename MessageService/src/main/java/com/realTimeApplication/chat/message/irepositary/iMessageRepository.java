package com.realTimeApplication.chat.message.irepositary;

import java.util.*;
import com.realTimeApplication.chat.message.model.*;

public interface iMessageRepository {

    public List<Message> GetAllMessages();
    Message GetMessageById(String messageId);
    Message AddMessage(Message message);
}
