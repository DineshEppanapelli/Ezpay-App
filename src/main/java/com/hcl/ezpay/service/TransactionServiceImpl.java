package com.hcl.ezpay.service;


import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.hcl.ezpay.dto.AdminTransactionDTO;
import com.hcl.ezpay.dto.TransactionDTO;
import com.hcl.ezpay.entity.BankAccountEntity;
import com.hcl.ezpay.entity.TransactionEntity;
import com.hcl.ezpay.entity.UserEntity;
import com.hcl.ezpay.repository.BankAccountRepository;
import com.hcl.ezpay.repository.TransactionRepository;
import com.hcl.ezpay.repository.UserRepository;


@Service

public class TransactionServiceImpl implements TransactionService {


    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
	private BankAccountRepository bankAccountRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private NotificationServiceImpl notificationService;

    @Override
    public String saveTransaction(TransactionEntity transaction) {


        transaction.setTransactionId("TXN" + System.currentTimeMillis());
        transaction.setPaymentTime(LocalDateTime.now());
        transactionRepository.save(transaction);
        return "Transaction Saved Successfully";

    }


    @Override

    public List<TransactionEntity> getAllTransactions() {


        return transactionRepository.findAll();

    }


    @Override

    public List<TransactionEntity> getTransactionsByAccountNumber(

            Long accountNumber) {


        return transactionRepository.findBySendersAccountNumberOrReciversAccountNumber(accountNumber, accountNumber);

    }
    
    public String sendMoneyByBankTransfer(String email,long accountNum,String ifscCode,double amount,long pin) {
		Optional<UserEntity> optionalUser = userRepository.findByUserEmail(email);
	    UserEntity user = optionalUser.orElse(null);
	     if (user == null) {
           return "Entered email doesn't exist";
        }
	     Optional<BankAccountEntity> optionalSendersBankData=bankAccountRepository.findByUserId(user.getUserId());
	     BankAccountEntity sendersBankData=optionalSendersBankData.orElse(null);
	     
	     Optional<BankAccountEntity> optionalReciversBankData=bankAccountRepository.findByAccountNumberAndIfscCode(accountNum,ifscCode);
	     BankAccountEntity reciversBankData=optionalReciversBankData.orElse(null);
	     
	     TransactionEntity transaction=new TransactionEntity();
	     
	     if (sendersBankData == null) {
           return "User Didn't have Account";
        }
	     if (sendersBankData.getPin()!=pin) {
	    	 return "Entered Pin is Invalid";
	    	 
	     }
	    if(reciversBankData!=null) {
	    	
	    	transaction.setSendersAccountNumber(sendersBankData.getAccountNumber());
		    transaction.setReciversAccountNumber(reciversBankData.getAccountNumber());
		    transaction.setSendersName(sendersBankData.getUserName());
		    transaction.setReciversName(reciversBankData.getUserName());
		    transaction.setPaymentMethod("Bank Transfer");
		    transaction.setTransactionType("TRANSFERED");
		    transaction.setAmount(amount);
		    transaction.setSenderUpiId(sendersBankData.getUpiId());
		    transaction.setReciversUpiId(reciversBankData.getUpiId());
	    	if(amount>sendersBankData.getBalance()) {
	    		transaction.setStatus("FAILED");
	    		transaction.setRemarks("Insufficent Balance");
	    		saveTransaction(transaction);
	            notificationService.saveNotification(user.getUserId(), "Money Sent fail due to Insufficent Balance");
	            notificationService.saveNotification(reciversBankData.getUserId(), "Money Recive fail due to Insufficent Balance");

	    		return "Insufficent Balance";
	    	}
	    	else {
	    		sendersBankData.setBalance(sendersBankData.getBalance()-amount);
	    		reciversBankData.setBalance(reciversBankData.getBalance()+amount);
			    bankAccountRepository.save(sendersBankData);
			    bankAccountRepository.save(reciversBankData);
			    transaction.setStatus("SUCESS");
	    		transaction.setRemarks("PAYMENT TRANSFERED SUCESSFULLY");
	    		saveTransaction(transaction);
	            notificationService.saveNotification(user.getUserId(), "Money sent Sucessfully using Bank Transfer \nAmount:- ₹"+amount);
	            notificationService.saveNotification(reciversBankData.getUserId(), "Money Recive Sucessfully using Bank Transfer \nAmount:- ₹"+amount);

			    return "Money send Sucessfully Sucessfully";	
	    	}
	    }
	    return "Invalid Credentials";
	}
	
	
	public String sendMoneyByupiId(String email,String upiId,double amount,long pin) {
		Optional<UserEntity> optionalUser = userRepository.findByUserEmail(email);
	    UserEntity user = optionalUser.orElse(null);
	     if (user == null) {
           return "Entered email doesn't exist";
        }
	     Optional<BankAccountEntity> optionalSendersBankData=bankAccountRepository.findByUserId(user.getUserId());
	     BankAccountEntity sendersBankData=optionalSendersBankData.orElse(null);
	     
	     Optional<BankAccountEntity> optionalReciversBankData=bankAccountRepository.findByUpiId(upiId);
	     BankAccountEntity reciversBankData=optionalReciversBankData.orElse(null);
	     
	     
	     
	     TransactionEntity transaction=new TransactionEntity();
	     
	     if (sendersBankData == null) {
           return "User Didn't have Account";
        }
	    
	     if (sendersBankData.getPin()!=pin) {
	    	 return "Entered Pin is Invalid";
	    	 
	     }
	    
	    if(reciversBankData!=null) {
	    	transaction.setSendersAccountNumber(sendersBankData.getAccountNumber());
		    transaction.setReciversAccountNumber(reciversBankData.getAccountNumber());
		    transaction.setSendersName(sendersBankData.getUserName());
		    transaction.setReciversName(reciversBankData.getUserName());
		    transaction.setPaymentMethod("UPI PAYMENT");
		    transaction.setTransactionType("TRANSFERED");
		    transaction.setAmount(amount);
		    transaction.setSenderUpiId(sendersBankData.getUpiId());
		    transaction.setReciversUpiId(reciversBankData.getUpiId());
	    	if(amount>sendersBankData.getBalance()) {
	    		transaction.setStatus("FAILED");
	    		transaction.setRemarks("Insufficent Balance");
	    		saveTransaction(transaction);
	            notificationService.saveNotification(user.getUserId(), "Money Sent fail due to Insufficent Balance");
	            notificationService.saveNotification(reciversBankData.getUserId(), "Money Recive fail due to Insufficent Balance");

	    		return "Insufficent Balance";
	    	}
	    	else {
	    		sendersBankData.setBalance(sendersBankData.getBalance()-amount);
	    		reciversBankData.setBalance(reciversBankData.getBalance()+amount);
			    bankAccountRepository.save(sendersBankData);
			    bankAccountRepository.save(reciversBankData);
			    transaction.setStatus("SUCESS");
	    		transaction.setRemarks("PAYMENT TRANSFERED SUCESSFULLY");
	    		saveTransaction(transaction);
	            notificationService.saveNotification(user.getUserId(), "Money sent Sucessfully using UPI PAYMENT \nAmount:- ₹"+amount);
	            notificationService.saveNotification(reciversBankData.getUserId(), "Money Recive Sucessfully using UPI PAYMENT \nAmount:- ₹"+amount);

			    return "Money send Sucessfully ";
	    	}
	    }
	    return "Invalid Credentials";
	}
	
	public Page<TransactionDTO> getUserTransactions(Long accountNumber,int page,int size){


	    Page<TransactionEntity> transactions =

	            transactionRepository.findBySendersAccountNumberOrReciversAccountNumberOrderByPaymentTimeDesc(

	                    accountNumber,

	                    accountNumber,

	                    PageRequest.of(page,size));


	    return transactions.map(txn -> {


	        TransactionDTO dto = new TransactionDTO();


	        dto.setTransactionId(txn.getTransactionId());

	        dto.setAmount(txn.getAmount());

	        dto.setStatus(txn.getStatus());

	        dto.setRemarks(txn.getRemarks());

	        dto.setPaymentMethod(txn.getPaymentMethod());

	        dto.setPaymentTime(txn.getPaymentTime());


	        dto.setSenderName(txn.getSendersName());

	        dto.setReceiverName(txn.getReciversName());


	        dto.setSenderAccountNumber(

	                txn.getSendersAccountNumber());


	        dto.setReceiverAccountNumber(

	                txn.getReciversAccountNumber());


	        dto.setSenderUpiId(txn.getSenderUpiId());

	        dto.setReceiverUpiId(txn.getReciversUpiId());


	        if(accountNumber.equals(

	                txn.getSendersAccountNumber())) {


	            dto.setTransactionType("DEBIT");

	        } else {


	            dto.setTransactionType("CREDIT");

	        }


	        return dto;

	    });

	}
	 
	
	public Page<AdminTransactionDTO>

	getAllTransactions(

	        int page,

	        int size) {


	    Page<TransactionEntity> transactions =

	            transactionRepository

	              .findAllByOrderByPaymentTimeDesc(

	                     PageRequest.of(page,size));


	    return transactions.map(txn -> {


	        AdminTransactionDTO dto =

	                new AdminTransactionDTO();


	        dto.setTransactionId(

	                txn.getTransactionId());


	        dto.setSenderName(

	                txn.getSendersName());


	        dto.setReceiverName(

	                txn.getReciversName());


	        dto.setSenderUpiId(

	                txn.getSenderUpiId());


	        dto.setReceiverUpiId(

	                txn.getReciversUpiId());


	        dto.setSenderAccountNumber(

	                txn.getSendersAccountNumber());


	        dto.setReceiverAccountNumber(

	                txn.getReciversAccountNumber());


	        dto.setAmount(

	                txn.getAmount());


	        dto.setPaymentMethod(

	                txn.getPaymentMethod());


	        dto.setStatus(

	                txn.getStatus());


	        dto.setRemarks(

	                txn.getRemarks());


	        dto.setPaymentTime(

	                txn.getPaymentTime());


	        return dto;

	    });

	}
	 

}
 