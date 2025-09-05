package com.realTimeApplication.chat.user.repositary;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import com.realTimeApplication.chat.user.model.User;

public class UserRowMapper implements RowMapper<User> {

    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {

        if(rs == null) {
            return null;
        }

    String userId = rs.getString("userId");  
    String username = rs.getString("username"); 
    String email = rs.getString("email"); 
    String password = rs.getString("password"); 
    return new User(userId, username, email, password);
    }
}
