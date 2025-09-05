package com.realTimeApplication.chat.user.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserDto {
    @JsonProperty("userid")
    String _UserId;

    @JsonProperty("username")
    String _Username;

    @JsonProperty("email")
    String _Email;

    @JsonProperty("password")
    String _Password;

    public UserDto() {

    }

    public UserDto(String userId, String userName, String email, String password) {
        this._UserId = userId;
        this._Username = userName;
        this._Email = email;
        this._Password = password;
    }

    //getters and setters

    //UserId
    public String get_UserId() {
        return _UserId;
    }
    public void set_UserId(String userId) {
        _UserId = userId;
    }

    //Username
    public String get_Username() {
        return _Username;
    }
    public void set_Username(String username) {
        _Username = username;
    }

    //Email
    public String get_Email() {
        return _Email;
    }
    public void set_Email(String email) {
        _Email = email;
    }

    //Password
    public String get_Password() {
        return _Password;
    }
    public void set_Password(String password) {
        _Password = password;
    }


}
