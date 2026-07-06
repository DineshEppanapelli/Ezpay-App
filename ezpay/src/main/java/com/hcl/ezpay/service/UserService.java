package com.hcl.ezpay.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.ezpay.entity.UserEntity;
import com.hcl.ezpay.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
    private JavaMailSender mailSender;
 
    // Generate OTP
    public String generateOTP() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }
	
    //sending OTP to email
	public void sendOTP(String email, String otp) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Your OTP Code");
        msg.setText("Your OTP is: " + otp);
        mailSender.send(msg);
        
    }
	
	
	// Verify OTP
    public String verify(String email, String otp) {
    	Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
    	 
    	UserEntity user = optionalUser.orElse(null);

        if (user.getOtp().equals(otp)) {
            user.setVerified(true);
            userRepo.save(user);
            return "Verified Successfully";
        }
        userRepo.deleteById(user.getUserId());
        return "Invalid OTP";
    }
	
    //REgister USER
    public boolean registerUser(UserEntity user) {
    	 
        if(userRepo.existsByUserEmail(user.getUserEmail())) {
            return false;
        }
     
        String encodedPassword = passwordEncoder.encode(user.getUserPassword());
        user.setUserPassword(encodedPassword);
     
        Long seq = userRepo.getNextSequenceValue();
        String userId = "USER" + seq;
        user.setUserId(userId);
     
        user.setRegistrationDate(LocalDate.now());
        user.setRole("USER");
        user.setISActive(true);
     
        String otp = generateOTP();
        user.setOtp(otp);
        user.setVerified(false);
     
        sendOTP(user.getUserEmail(), otp);
     
        userRepo.save(user);
     
        return true;   // ✅ must match
    }
     
    public String login(String email,String password) {
    	Optional<UserEntity> optionalUser=userRepo.findByUserEmail(email);
    	UserEntity user=optionalUser.orElse(null);
    	if(user!=null) {
    		if(passwordEncoder.matches(password,user.getUserPassword())) {
    			String otp = generateOTP();
    	        user.setOtp(otp);
    	        user.setVerified(false);
    	     
    	        sendOTP(user.getUserEmail(), otp);
    	     
    	        userRepo.save(user);
    			return "OTP sent Sucessfully";
    		}
    		else {
    			return "Password Invalid";
    		}
    		
    	}1
    	
    	return "Enter Email Not Exitsed!.";
    }
    
	public List<UserEntity> getAllUsers(){
		return userRepo.findAll();
	}

}
