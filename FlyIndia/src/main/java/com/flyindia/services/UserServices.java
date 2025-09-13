package com.flyindia.services;

import java.util.Optional;

import com.flyindia.model.User;

public interface UserServices {

    public User registerUser(User user) ;

    public Optional<User> findByEmail(String email) ;
}
