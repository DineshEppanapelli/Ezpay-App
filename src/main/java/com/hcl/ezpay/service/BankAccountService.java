package com.hcl.ezpay.service;

import org.springframework.web.multipart.MultipartFile;

import com.hcl.ezpay.dto.UserHeaderDto;
import com.hcl.ezpay.entity.BankAccountEntity;

public interface BankAccountService {
	
	public String createBankAccount(String email,String userName,String adharNumber,String panNumber, String upiId,Long pin,MultipartFile file) ;
     
     public String setPin(String email,long pin);
     
     public String updateUpiId(String email,String upiId);
     
     public String addBalance(String email,double amount);
     
     public UserHeaderDto getUserHeader(String email);
     
     
 
     
     
     
     
     
     
}
