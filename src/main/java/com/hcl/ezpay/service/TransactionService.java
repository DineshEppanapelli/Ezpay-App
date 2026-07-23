package com.hcl.ezpay.service;


import java.util.List;

import org.springframework.data.domain.Page;

import com.hcl.ezpay.dto.AdminTransactionDTO;
import com.hcl.ezpay.dto.TransactionDTO;
import com.hcl.ezpay.entity.TransactionEntity;


public interface TransactionService {


    String saveTransaction(TransactionEntity transaction);


    List<TransactionEntity> getAllTransactions();


    List<TransactionEntity> getTransactionsByAccountNumber(Long accountNumber);
    
    String sendMoneyByBankTransfer(String email,long accountNum,String ifscCode,double amount,long pin);
    
    String sendMoneyByupiId(String email,String upiId,double amount,long pin);
    
    Page<TransactionDTO> getUserTransactions(Long accountNumber,int page,int size);
    
    Page<AdminTransactionDTO> getAllTransactions(int page,int size) ;

}
 