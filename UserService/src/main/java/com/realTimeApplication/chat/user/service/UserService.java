package com.realTimeApplication.chat.user.service;

import org.apache.logging.log4j.message.Message;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import com.realTimeApplication.chat.user.model.User;
import com.realTimeApplication.chat.user.dto.UserDto;
import com.realTimeApplication.chat.user.irepositary.iUserRepository;

@Service(value = "UserService")
public class UserService {

    private final iUserRepository _UserRepository;
    private final ModelMapper _ModelMapper;

    @Autowired
    public UserService(iUserRepository userRepository, ModelMapper modelMapper) {
        this._UserRepository = userRepository;
        this._ModelMapper = modelMapper;
    }

    public List<UserDto> GetAllUsers() {
        List<User> users = _UserRepository.GetAllUsers();
        List<UserDto> userDtos = new ArrayList<>();
        for(User u : users) {
            //to convert model to a dto class
            UserDto dto = _ModelMapper.map(u, UserDto.class);
            userDtos.add(dto);
        }
        return userDtos;
    }
    public UserDto GetUserById(String userId) {
        User u = _UserRepository.GetUserById(userId);
        UserDto dto = _ModelMapper.map(u, UserDto.class);
        return dto;
    }
    public String GetUserNameById(String userId) {
        return _UserRepository.GetUserNameById(userId);
    }
}
