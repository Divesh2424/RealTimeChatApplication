package com.realTimeApplication.chat.user.repositary;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.realTimeApplication.chat.user.irepositary.iUserRepository;
import com.realTimeApplication.chat.user.model.User;

@Repository(value = "UserRepository")
public class UserRepository implements iUserRepository{

    JdbcTemplate _JdbcTemplate;

    @Autowired
    UserRepository(JdbcTemplate jdbcTemplate)
    {
        this._JdbcTemplate = jdbcTemplate; 
    }

    @Override
    public List<User> GetAllUsers() {
        List<User> users;
        String sql = "select * from User";
        try {
            
           users = _JdbcTemplate.query(sql, new UserRowMapper());
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error fetching messages: " + e.getMessage());
            return null;
        }
        return users;
    }

    @Override
    public User GetUserById(String userId) {
        String sql = "select * from User where userId = ?";
        try {
            User u = _JdbcTemplate.queryForObject(sql, new UserRowMapper(), userId);
            return u;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error fetching user for user id : " + userId + " , " + e.getMessage());
        }
        return null;
    }

    @Override
    public String GetUserNameById(String userId) {
        String sql = "select username from User where userId = ?";
        try {
            String username = _JdbcTemplate.queryForObject(sql, String.class, userId);
            return username;
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error fetching user name by ID : " + e.getMessage());
        }
        return null;
    }
}
