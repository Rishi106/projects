package com.omni.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.omni.dto.ResponseMessage;
import com.omni.model.Users;
import com.omni.service.UserService;
import com.omni.util.Constants;



@RestController
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<ResponseMessage> userRegistration(@RequestBody Users user) {
		Users register = userService.userRegister(user);
		
		return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "user registration successfully..", register));
	}
	
	@PutMapping("/update{/email}")
	public ResponseEntity<ResponseMessage> updateByEmail(@PathVariable String email, @RequestBody Users user) {
		try {
			
			Users byEmail = userService.updateUserByEmail(email, user);
			return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "user updated successfully..", byEmail));

			
		}
		catch (Exception e) {
			return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_UNAUTHORIZED, Constants.FAILTURE, "user email not found ", null));

		}
		
 		
	}
	
	
	@PutMapping("/update{/id}")
	public ResponseEntity<ResponseMessage> updateById(@PathVariable Long id, @RequestBody Users user) {
		try {
			
			Users byId = userService.updateUserById(id, user);
			return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "user updated  successfully ..", byId));
		}
		catch (Exception e) {
			return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_UNAUTHORIZED, Constants.FAILTURE, "user id not found ", null));

		}
	}
	@GetMapping("/getUsers")
	public ResponseEntity<ResponseMessage> getAllUsers() {
		
		List<Users> list = userService.findAllUsers();
		
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Show all users ", list, null));
		
		
		
 	}
	
	
	
}
