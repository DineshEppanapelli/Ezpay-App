package com.hcl.ezpay.service;

import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hcl.ezpay.dto.UserHeaderDto;
import com.hcl.ezpay.entity.BankAccountEntity;
import com.hcl.ezpay.entity.UserEntity;
import com.hcl.ezpay.repository.BankAccountRepository;
import com.hcl.ezpay.repository.UserRepository;

@Service
public class BankAccountServiceImpl implements BankAccountService {

	@Autowired
	private BankAccountRepository bankAccountRepository;
	
	@Autowired
	private UserRepository userRepository;
	

	public String createBankAccount(

	        String email,

	        String userName,

	        String adharNumber,

	        String panNumber,

	        String upiId,

	        Long pin,

	        MultipartFile file) {


	    try {


	        Optional<UserEntity> optionalUser =

	                userRepository.findByUserEmail(email);


	        if (!optionalUser.isPresent()) {

	            return "User not found";

	        }


	        UserEntity user = optionalUser.get();


	        BankAccountEntity entity = new BankAccountEntity();


	        entity.setUserId(user.getUserId());

	        entity.setUserName(userName);

	        entity.setAdharNumber(adharNumber);

	        entity.setPanNumber(panNumber);

	        entity.setUpiId(upiId);

	        entity.setPin(pin);


	        entity.setAccountNumber(bankAccountRepository.getNextAccountNumber());

	        entity.setIfscCode("EZPYN001234");

	        entity.setBranchName("EZPAY MAIN");

	        entity.setBalance(0);


	        entity.setProfilePic(file.getBytes());


	        bankAccountRepository.save(entity);


	        return "Account Created Successfully";


	    } catch (Exception e) {

	        return "Error creating account";

	    }

	}
	 
	
	public String setPin(String email,long pin) {
		Optional<UserEntity> optionalUser = userRepository.findByUserEmail(email);
	    UserEntity user = optionalUser.orElse(null);
	     if (user == null) {
           return "Entered email doesn't exist";
        }
	     Optional<BankAccountEntity> optionalBankAccountEntity=bankAccountRepository.findByUserId(user.getUserId());
	     BankAccountEntity bankAccountEntity=optionalBankAccountEntity.orElse(null);
	     
	     if (bankAccountEntity == null) {
           return "User Didn't have Account";
        }
	    bankAccountEntity.setPin(pin);
	    bankAccountRepository.save(bankAccountEntity);
	    return "Pin Set Sucessfully";
	    
	}
	
	public String updateUpiId(String email,String upiId) {
		Optional<UserEntity> optionalUser = userRepository.findByUserEmail(email);
	    UserEntity user = optionalUser.orElse(null);
	     if (user == null) {
           return "Entered email doesn't exist";
        }
	     Optional<BankAccountEntity> optionalBankAccountEntity=bankAccountRepository.findByUserId(user.getUserId());
	     BankAccountEntity bankAccountEntity=optionalBankAccountEntity.orElse(null);
	     
	     if (bankAccountEntity == null) {
           return "User Didn't have Account";
        }
	    bankAccountEntity.setUpiId(upiId);
	    bankAccountRepository.save(bankAccountEntity);
	    return "UPI Id Set Sucessfully";
	    
	}
	
	

	
	public String addBalance(String email,double amount) {
		Optional<UserEntity> optionalUser = userRepository.findByUserEmail(email);
	    UserEntity user = optionalUser.orElse(null);
	     if (user == null) {
           return "Entered email doesn't exist";
        }
	     Optional<BankAccountEntity> optionalBankAccountEntity=bankAccountRepository.findByUserId(user.getUserId());
	     BankAccountEntity bankAccountEntity=optionalBankAccountEntity.orElse(null);
	     
	     if (bankAccountEntity == null) {
           return "User Didn't have Account";
        }
	    bankAccountEntity.setBalance(bankAccountEntity.getBalance()+amount);
	    bankAccountRepository.save(bankAccountEntity);
	    return "Money Added Sucessfully";
	}
	
	public UserHeaderDto getUserHeader(String email) {


	    Optional<UserEntity> optionalUser =

	            userRepository.findByUserEmail(email);


	    if (!optionalUser.isPresent()) {

	        return null;

	    }


	    UserEntity user = optionalUser.get();


	    Optional<BankAccountEntity> optionalAccount =

	            bankAccountRepository.findByUserId(user.getUserId());


	    if (!optionalAccount.isPresent()) {

	        return null;

	    }


	    BankAccountEntity account = optionalAccount.get();


	    UserHeaderDto dto = new UserHeaderDto();


	    dto.setUserName(account.getUserName());

	    dto.setUserId(user.getUserId());


	    if (account.getProfilePic() != null) {

	        dto.setProfileImage(

	                Base64.getEncoder().encodeToString(account.getProfilePic())

	        );

	    }


	    return dto;

	}

	 
	 
	 
	
	
	
	
}
