package com.hcl.ezpay;


import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.doReturn;

import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;


import java.util.Arrays;

import java.util.List;

import java.util.Optional;


import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.TransactionRepository;

import com.hcl.ezpay.repository.UserRepository;
import com.hcl.ezpay.service.NotificationServiceImpl;
import com.hcl.ezpay.service.TransactionServiceImpl;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.Spy;

import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)

//Total = 10 JUnit Test Cases


class TransactionServiceImplTest {


    @Mock

    private TransactionRepository transactionRepository;


    @Mock

    private BankAccountRepository bankAccountRepository;


    @Mock

    private UserRepository userRepository;


    @Mock

    private NotificationServiceImpl notificationService;


    @Spy

    @InjectMocks

    private TransactionServiceImpl transactionService;


    private UserEntity user;

    private BankAccountEntity sender;

    private BankAccountEntity receiver;

    private TransactionEntity transaction;


    @BeforeEach

    void setUp() {


        user = new UserEntity();

        user.setUserId("USER1001");

        user.setUserEmail("test@gmail.com");


        sender = new BankAccountEntity();

        sender.setUserId("USER1001");

        sender.setUserName("Sender");

        sender.setAccountNumber(111111111111L);

        sender.setIfscCode("EZPYN001234");

        sender.setBalance(5000.0);

        sender.setPin(123456L);

        sender.setUpiId("sender@ezpay");


        receiver = new BankAccountEntity();

        receiver.setUserId("USER1002");

        receiver.setUserName("Receiver");

        receiver.setAccountNumber(222222222222L);

        receiver.setIfscCode("EZPYN001234");

        receiver.setBalance(2000.0);

        receiver.setPin(123456L);

        receiver.setUpiId("receiver@ezpay");


        transaction = new TransactionEntity();

        transaction.setTransactionId("TXN123");

        transaction.setAmount(1000.0);

    }


    @Test

    void testSaveTransaction() {


        String result =

                transactionService.saveTransaction(transaction);


        assertEquals(

                "Transaction Saved Successfully",

                result);


        verify(transactionRepository).save(transaction);

    }


    @Test

    void testGetAllTransactions() {


        when(transactionRepository.findAll())

                .thenReturn(Arrays.asList(transaction));


        List<TransactionEntity> result =

                transactionService.getAllTransactions();


        assertEquals(1, result.size());


        verify(transactionRepository).findAll();

    }


    @Test

    void testGetTransactionsByAccountNumber() {


        when(transactionRepository

                .findBySendersAccountNumberOrReciversAccountNumber(

                        111111111111L,

                        111111111111L))

                .thenReturn(Arrays.asList(transaction));


        List<TransactionEntity> result =

                transactionService

                        .getTransactionsByAccountNumber(

                                111111111111L);


        assertEquals(1, result.size());

    }


    @Test

    void testSendMoneyByBankTransferSuccess() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(sender));


        when(bankAccountRepository

                .findByAccountNumberAndIfscCode(

                        222222222222L,

                        "EZPYN001234"))

                .thenReturn(Optional.of(receiver));


        doReturn("Transaction Saved Successfully")

                .when(transactionService)

                .saveTransaction(any(TransactionEntity.class));


        String result =

                transactionService.sendMoneyByBankTransfer(

                        "test@gmail.com",

                        222222222222L,

                        "EZPYN001234",

                        1000.0,

                        123456L);


        assertEquals(

                "Money send Sucessfully Sucessfully",

                result);

    }


    @Test

    void testSendMoneyByBankTransferUserNotFound() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.empty());


        String result =

                transactionService.sendMoneyByBankTransfer(

                        "test@gmail.com",

                        222222222222L,

                        "EZPYN001234",

                        1000,

                        123456);


        assertEquals(

                "Entered email doesn't exist",

                result);

    }


    @Test

    void testSendMoneyByBankTransferInvalidPin() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(sender));


        String result =

                transactionService.sendMoneyByBankTransfer(

                        "test@gmail.com",

                        222222222222L,

                        "EZPYN001234",

                        1000,

                        999999);


        assertEquals(

                "Entered Pin is Invalid",

                result);

    }


    @Test

    void testSendMoneyByBankTransferInsufficientBalance() {


        sender.setBalance(100.0);


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(sender));


        when(bankAccountRepository

                .findByAccountNumberAndIfscCode(

                        222222222222L,

                        "EZPYN001234"))

                .thenReturn(Optional.of(receiver));


        doReturn("Transaction Saved Successfully")

                .when(transactionService)

                .saveTransaction(any(TransactionEntity.class));


        String result =

                transactionService.sendMoneyByBankTransfer(

                        "test@gmail.com",

                        222222222222L,

                        "EZPYN001234",

                        1000,

                        123456);


        assertEquals(

                "Insufficent Balance",

                result);

    }


    @Test

    void testSendMoneyByUpiSuccess() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(sender));


        when(bankAccountRepository.findByUpiId("receiver@ezpay"))

                .thenReturn(Optional.of(receiver));


        doReturn("Transaction Saved Successfully")

                .when(transactionService)

                .saveTransaction(any(TransactionEntity.class));


        String result =

                transactionService.sendMoneyByupiId(

                        "test@gmail.com",

                        "receiver@ezpay",

                        500.0,

                        123456);


        assertEquals(

                "Money send Sucessfully ",

                result);

    }


    @Test

    void testSendMoneyByUpiInvalidPin() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(sender));


        String result =

                transactionService.sendMoneyByupiId(

                        "test@gmail.com",

                        "receiver@ezpay",

                        500.0,

                        111111);


        assertEquals(

                "Entered Pin is Invalid",

                result);

    }


    @Test

    void testSendMoneyByUpiUserNotFound() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.empty());


        String result =

                transactionService.sendMoneyByupiId(

                        "test@gmail.com",

                        "receiver@ezpay",

                        500.0,

                        123456);


        assertEquals(

                "Entered email doesn't exist",

                result);

    }

}
 