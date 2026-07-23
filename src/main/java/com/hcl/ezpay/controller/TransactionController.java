package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.hcl.ezpay.dto.AdminTransactionDTO;
import com.hcl.ezpay.dto.TransactionDTO;
import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.service.TransactionService;


@RestController
@RequestMapping("/transaction")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {
    
	@Autowired
    private TransactionService transactionService;


    @PostMapping("/save")
    public String saveTransaction(@RequestBody TransactionEntity transaction) {
        return transactionService.saveTransaction(transaction);

    }

    @GetMapping("/getAll")
    public List<TransactionEntity> getAllTransactions() {
        return transactionService.getAllTransactions();

    }


    @GetMapping("/getByAccountNumber/{accountNumber}")
    public List<TransactionEntity> getTransactionsByAccountNumber(@PathVariable Long accountNumber) {
        return transactionService.getTransactionsByAccountNumber(accountNumber);

    }
    
    @PostMapping("/sendMoneyByBankTransfer")
    public String sendMoneyByBankTransfer(@RequestParam String email,@RequestParam Long accountNum,@RequestParam String ifscCode,@RequestParam double amount,@RequestParam long pin) {
        return transactionService.sendMoneyByBankTransfer(email,accountNum,ifscCode,amount,pin);

    }


    @PostMapping("/sendMoneyByUpi")
    public String sendMoneyByUpi(@RequestParam String email,@RequestParam String upiId,@RequestParam double amount,@RequestParam long pin) {
        return transactionService.sendMoneyByupiId(email,upiId,amount,pin);

    }
    
    @GetMapping("/history/{accountNumber}")

    public Page<TransactionDTO> getUserTransactions(

            @PathVariable Long accountNumber,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size){


        return transactionService.getUserTransactions(

                accountNumber,

                page,

                size);

    }
     
    @GetMapping("/admin/transactions")

    public Page<AdminTransactionDTO>

    getAllTransactions(


    @RequestParam int page,

    @RequestParam int size){


        return transactionService

                .getAllTransactions(

                    page,

                    size);

    }
     

}
 