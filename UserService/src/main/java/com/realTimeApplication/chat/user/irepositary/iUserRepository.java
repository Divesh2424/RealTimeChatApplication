package com.realTimeApplication.chat.user.irepositary;

import java.util.List;
import com.realTimeApplication.chat.user.model.User;

public interface iUserRepository {
    public List<User> GetAllUsers();
    User GetUserById(String userId);
    String GetUserNameById(String userId);
}
