package com.hcl.ezpay;



import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;


import java.util.Arrays;

import java.util.List;

import java.util.Optional;


import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.BillEntity;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.BillRepository;

import com.hcl.ezpay.repository.TransactionRepository;
import com.hcl.ezpay.service.BillServiceImpl;
import com.hcl.ezpay.service.NotificationServiceImpl;
import com.hcl.ezpay.service.TransactionServiceImpl;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)

//Total = 9 JUnit Test Cases

class BillServiceImplTest {


    @Mock

    private BillRepository billRepository;


    @Mock

    private TransactionRepository transactionRepository;


    @Mock

    private NotificationServiceImpl notificationService;


    @Mock

    private TransactionServiceImpl transactionService;


    @Mock

    private BankAccountRepository bankAccountRepository;


    @InjectMocks

    private BillServiceImpl billService;


    private BillEntity bill;

    private BankAccountEntity account;


    @BeforeEach

    void setUp() {


        bill = new BillEntity();

        bill.setBillId(1L);

        bill.setUserId("USER1001");

        bill.setCategory("Electricity");

        bill.setAmount(500.0);

        bill.setStatus("PENDING");


        account = new BankAccountEntity();

        account.setUserId("USER1001");

        account.setUserName("Kumar");

        account.setUpiId("kumar@ezpay");

        account.setAccountNumber(123456789012L);

        account.setBalance(5000.0);

        account.setPin(123456L);

    }


    @Test

    void testAddBill() {


        String result = billService.addBill(bill);


        assertEquals("Bill Added Successfully", result);


        verify(billRepository).save(bill);

    }


    @Test

    void testGetBills() {


        List<BillEntity> bills = Arrays.asList(bill);


        when(billRepository.findByUserId("USER1001"))

                .thenReturn(bills);


        List<BillEntity> result =

                billService.getBills("USER1001");


        assertEquals(1, result.size());


        verify(billRepository).findByUserId("USER1001");

    }


    @Test

    void testPayBillSuccess() {


        when(billRepository.findById(1L))

                .thenReturn(Optional.of(bill));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                billService.payBill(1L, 123456L);


        assertEquals(

                "Bill Paid Successfully",

                result);


        assertEquals(

                "PAID",

                bill.getStatus());


        assertEquals(

                4500.0,

                account.getBalance());


        verify(bankAccountRepository).save(account);

        verify(billRepository).save(bill);

        verify(transactionService)

                .saveTransaction(any(TransactionEntity.class));

    }


    @Test

    void testPayBillAlreadyPaid() {


        bill.setStatus("PAID");


        when(billRepository.findById(1L))

                .thenReturn(Optional.of(bill));


        String result =

                billService.payBill(1L, 123456L);


        assertEquals(

                "Bill Already Paid",

                result);

    }


    @Test

    void testPayBillBillNotFound() {


        when(billRepository.findById(1L))

                .thenReturn(Optional.empty());


        RuntimeException exception =

                assertThrows(

                        RuntimeException.class,

                        () -> billService.payBill(

                                1L,

                                123456L));


        assertEquals(

                "Bill Not Found",

                exception.getMessage());

    }


    @Test

    void testPayBillAccountNotFound() {


        when(billRepository.findById(1L))

                .thenReturn(Optional.of(bill));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.empty());


        String result =

                billService.payBill(1L, 123456L);


        assertEquals(

                "Account Not Found",

                result);

    }


    @Test

    void testPayBillInvalidPin() {


        when(billRepository.findById(1L))

                .thenReturn(Optional.of(bill));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                billService.payBill(1L, 999999L);


        assertEquals(

                "Invalid Pin",

                result);

    }


    @Test

    void testPayBillInsufficientBalance() {


        account.setBalance(100.0);


        when(billRepository.findById(1L))

                .thenReturn(Optional.of(bill));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                billService.payBill(1L, 123456L);


        assertEquals(

                "Insufficient Balance",

                result);


        verify(transactionService)

                .saveTransaction(any(TransactionEntity.class));


        verify(notificationService)

                .saveNotification(

                        "USER1001",

                        "Money Sent fail due to Insufficent Balance");

    }


    @Test

    void testUpdateBill() {


        String result =

                billService.updateBill(bill);


        assertEquals(

                "Bill Updated Successfully",

                result);


        verify(billRepository).save(bill);

    }

}
 
