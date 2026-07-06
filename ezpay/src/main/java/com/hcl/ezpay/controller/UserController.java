package com.hcl.ezpay.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.ezpay.entity.UserEntity;
import com.hcl.ezpay.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins="http://localhost:4200")
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<Boolean> createUser(@RequestBody UserEntity user) {
		return ResponseEntity.ok(userService.registerUser(user));
		
	}
	
	@GetMapping
	public List<UserEntity> getUers(){
		return userService.getAllUsers();
	}
	
	@PostMapping("/verify")
	public String verifyOtp(@RequestBody Map<String, String> data) {
			 
		    String email = data.get("email");
		    String otp = data.get("otp");
		    return userService.verify(email, otp);
	}
	@PostMapping("/login")
	public String login(@RequestBody Map<String,String> data) {
		String email=data.get("email");
		String password=data.get("password");
		return userService.login(email, password);
	}

}
