package com.flyindia.services.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flyindia.model.User;
import com.flyindia.repository.UserRepository;
import com.flyindia.services.UserServices;

@Service
public class UserServicesImplementation implements UserServices{

	@Autowired
    private UserRepository userRepository;

	@Override
    public User registerUser(User user) {
        // You should hash the password here in real app
        return userRepository.save(user);
    }


	@Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

}
