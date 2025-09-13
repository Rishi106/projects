package com.omni.service.impl;

import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.omni.model.Users;
import com.omni.repository.UserRepository;
import com.omni.service.UserService;

@Service
public class UserServiceImplematationClass implements UserService{
	
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public Users userRegister(Users user) {
		String encodePassword= Base64.getEncoder().encodeToString(user.getPassword().getBytes());
		user.setPassword(encodePassword);
		
 		return userRepo.save(user);
	}

	@Override
	public Users updateUserById(Long id, Users user) {
		Users existingUser = userRepo.findById(id).orElseThrow(()-> new RuntimeException("user not found with id" +id));
		
		existingUser.setName(user.getName());
		existingUser.setEmail(user.getEmail());
		existingUser.setPassword(user.getPassword());
		existingUser.setAddress(user.getAddress());
 		return userRepo.save(existingUser);
	}

	@Override
	public Users updateUserByEmail(String email, Users user) {
		Users existingUser = userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("user not found with email "+ email ));
		
		existingUser.setName(user.getName());
		existingUser.setEmail(user.getEmail());
		existingUser.setPassword(user.getPassword());
		existingUser.setAddress(user.getAddress());
		

		return userRepo.save(existingUser);
	}

	@Override
	public List<Users> findAllUsers() {
		
		
 		return userRepo.findAll();

	}

	@Override
	public void deleteUser(long id) {
		userRepo.deleteById(id);
	}

	@Override
	public Users findUserById(long id) {
		return userRepo.findById(id).orElseThrow(()-> new RuntimeException("user not found with id" +id));
		
 	}

	@Override
	public Users findUserByEmail(String email) {
		
		return userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("user not found with email" +email));

 	}

}
