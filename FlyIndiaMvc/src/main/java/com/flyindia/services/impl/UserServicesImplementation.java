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


	@Override
	public User updateUser(User updatedUser) {


		 User existingUser = userRepository.findById(updatedUser.getId())
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        existingUser.setName(updatedUser.getName());

	        // Optionally, hash password here before saving
	        existingUser.setPassword(updatedUser.getPassword());

	        // You may want to prevent email change or validate it
	        // existingUser.setEmail(updatedUser.getEmail());

	        return userRepository.save(existingUser);
	}


	@Override
	public User getUserById(Long id) {
		// TODO Auto-generated method stub
        return userRepository.findById(id).orElse(null);
	}




}
