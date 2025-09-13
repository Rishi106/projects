package com.omni.service;

import java.util.List;

import com.omni.model.Users;

public interface UserService {
	
	
	public Users userRegister(Users user);
	
	
	public Users updateUserById(Long id , Users user);
	
	
	public Users updateUserByEmail(String email , Users user);

	
	public List<Users> findAllUsers();
	
	
	public void deleteUser(long id);
	
	public Users findUserById(long id);
	
	public Users findUserByEmail(String email);
	
	

}
