package com.realTimeApplication.chat.user.model;

public class User {
    String _UserId;
    String _Username;
    String _Email;
    String _Password;

    public User() {
        //default constructor
    }

    public User(String userId, String userName, String email, String password) {
        this._UserId = userId;
        this._Username = userName;
        this._Email = email;
        this._Password = password;
    }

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


