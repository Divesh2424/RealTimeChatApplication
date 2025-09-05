package com.realTimeApplication.chat.user.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realTimeApplication.chat.user.service.UserService;
import java.util.*;
import com.realTimeApplication.chat.user.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RequestMapping("/users")
@RestController
public class UserController {

    private final UserService _UserService;
    @Autowired
    UserController(UserService userService) {
        this._UserService = userService;
    }
    @GetMapping(path = "/getall")
    public List<UserDto> getAllUsers() {
        return _UserService.GetAllUsers();
    } 
    
    @GetMapping(path = "/user/{userId}")
    public UserDto getUserById(@PathVariable("userId") String userId) {
     return _UserService.GetUserById(userId);
    } 

    @GetMapping(path = "/username/{userId}")
    public String getUserNameById(@PathVariable("userId") String userId) {
        return _UserService.GetUserNameById(userId);
    }
    
}
