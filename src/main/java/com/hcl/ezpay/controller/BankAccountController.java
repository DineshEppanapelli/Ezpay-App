package com.hcl.ezpay.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hcl.ezpay.dto.UserHeaderDto;
import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.service.BankAccountServiceImpl;


@RestController

@RequestMapping("/bank")

@CrossOrigin(origins = "http://localhost:4200")

public class BankAccountController {


    @Autowired

    private BankAccountServiceImpl bankAccountService;


    @PostMapping("/createAccount")

    public ResponseEntity<String> createBankAccount(

            @RequestParam String email,

            @RequestParam String userName,

            @RequestParam String adharNumber,

            @RequestParam String panNumber,

            @RequestParam String upiId,

            @RequestParam Long pin,

            @RequestParam("file") MultipartFile file) {


        String response = bankAccountService.createBankAccount(

                email, userName, adharNumber, panNumber,

                upiId, pin, file

        );


        return ResponseEntity.ok(response);

    }

    

    @PostMapping("/setPin")
    public String setPin(@RequestParam String email,@RequestParam long pin) {
        return bankAccountService.setPin(email, pin);
    }


    @PostMapping("/updateUpiId")
    public String updateUpiId(@RequestParam String email,@RequestParam String upiId) {
        return bankAccountService.updateUpiId(email, upiId);
    }


    @PostMapping("/addBalance")
    public String addBalance(@RequestParam String email,@RequestParam double amount) {
        return bankAccountService.addBalance(email, amount);

    }
    
    @GetMapping("/user-header")
    public ResponseEntity<UserHeaderDto> getUserHeader(@RequestParam String email) {
     
    	return ResponseEntity.ok(bankAccountService.getUserHeader(email));

    }


    

}
 