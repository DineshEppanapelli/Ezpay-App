package com.hcl.ezpay.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.ezpay.entity.BankAccountEntity;
import com.hcl.ezpay.entity.BillEntity;
import com.hcl.ezpay.entity.TransactionEntity;
import com.hcl.ezpay.repository.BankAccountRepository;
import com.hcl.ezpay.repository.BillRepository;
import com.hcl.ezpay.repository.TransactionRepository;
import com.hcl.ezpay.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service

@Transactional

public class BillServiceImpl implements BillService {


    @Autowired

    private BillRepository billRepository;


    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
	private NotificationServiceImpl notificationService;
    
    @Autowired
    private TransactionServiceImpl transactionService;


    @Autowired

    private BankAccountRepository bankAccountRepository;


    @Override

    public String addBill(BillEntity bill) {


        bill.setStatus("PENDING");

        bill.setCreatedDate(LocalDateTime.now());


        billRepository.save(bill);


        return "Bill Added Successfully";

    }


    @Override

    public List<BillEntity> getBills(String userId) {


        return billRepository.findByUserId(userId);

    }


    @Override

    public String payBill(Long billId,long pin) {


    	BillEntity bill = billRepository.findById(billId).orElseThrow(() ->new RuntimeException("Bill Not Found"));


        if("PAID".equals(bill.getStatus())) {

            return "Bill Already Paid";

        }


        Optional<BankAccountEntity> optionalSendersBankData=bankAccountRepository.findByUserId(bill.getUserId());
	    BankAccountEntity senderAccount=optionalSendersBankData.orElse(null);

        if(senderAccount == null) {
            return "Account Not Found";

        }
        
        if(senderAccount.getPin()!=pin) {
        	return "Invalid Pin";
        }
        
        TransactionEntity transaction=new TransactionEntity();
        
        transaction.setSendersAccountNumber(senderAccount.getAccountNumber());
	    transaction.setReciversAccountNumber(null);
	    transaction.setSendersName(senderAccount.getUserName());
	    transaction.setReciversName(bill.getCategory());
	    transaction.setPaymentMethod("UPI PAYMENT");
	    transaction.setTransactionType("TRANSFERED");
	    transaction.setAmount(bill.getAmount());
	    transaction.setSenderUpiId(senderAccount.getUpiId());
	    transaction.setReciversUpiId(null);

        if(senderAccount.getBalance() < bill.getAmount()) {
        	transaction.setStatus("FAILED");
    		transaction.setRemarks("Insufficent Balance");
    		transactionService.saveTransaction(transaction);
            notificationService.saveNotification(bill.getUserId(), "Money Sent fail due to Insufficent Balance");

            return "Insufficient Balance";

        }

        senderAccount.setBalance(senderAccount.getBalance() - bill.getAmount());
        bankAccountRepository.save(senderAccount);

        bill.setStatus("PAID");
        billRepository.save(bill);
        
        transaction.setStatus("SUCESS");
		transaction.setRemarks("PAYMENT TRANSFERED SUCESSFULLY");
		transactionService.saveTransaction(transaction);
        notificationService.saveNotification(bill.getUserId(), "Money sent Sucessfully for "+bill.getCategory()+" \nAmount:- ₹"+bill.getAmount());

        return "Bill Paid Successfully";

    }


    @Override

    public String updateBill(BillEntity bill) {


        billRepository.save(bill);


        return "Bill Updated Successfully";

    }

}
 
