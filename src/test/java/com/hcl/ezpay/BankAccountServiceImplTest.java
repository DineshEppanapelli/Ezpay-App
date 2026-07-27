package com.hcl.ezpay;


import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.Mockito.*;


import java.util.Base64;

import java.util.Optional;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.web.multipart.MultipartFile;


import com.hcl.ezpay.dto.UserHeaderDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.UserRepository;
import com.hcl.ezpay.service.BankAccountServiceImpl;


@ExtendWith(MockitoExtension.class)

class BankAccountServiceImplTest {


    @Mock

    private BankAccountRepository bankAccountRepository;


    @Mock

    private UserRepository userRepository;


    @Mock

    private MultipartFile multipartFile;


    @InjectMocks

    private BankAccountServiceImpl bankAccountService;


    private UserEntity user;

    private BankAccountEntity account;


    @BeforeEach

    void setUp() {


        user = new UserEntity();

        user.setUserId("USER1001");

        user.setUserEmail("test@gmail.com");


        account = new BankAccountEntity();

        account.setUserId("USER1001");

        account.setUserName("Kumar");

        account.setAccountNumber(100001L);

        account.setBalance(1000.0);

        account.setUpiId("kumar@ezpay");

        account.setPin(123456L);

    }


    @Test

    void testCreateBankAccountSuccess() throws Exception {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.getNextAccountNumber())

                .thenReturn(100001L);


        when(multipartFile.getBytes())

                .thenReturn("image".getBytes());


        String result =

                bankAccountService.createBankAccount(

                        "test@gmail.com",

                        "Kumar",

                        "123412341234",

                        "ABCDE1234F",

                        "kumar@ezpay",

                        123456L,

                        multipartFile);


        assertEquals(

                "Account Created Successfully",

                result);


        verify(bankAccountRepository, times(1))

                .save(any(BankAccountEntity.class));

    }


    @Test

    void testCreateBankAccountUserNotFound() throws Exception {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.empty());


        String result =

                bankAccountService.createBankAccount(

                        "test@gmail.com",

                        "Kumar",

                        "123412341234",

                        "ABCDE1234F",

                        "kumar@ezpay",

                        123456L,

                        multipartFile);


        assertEquals("User not found", result);

    }


    @Test

    void testUpdatePinSuccess() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                bankAccountService.updatePin(

                        "test@gmail.com",

                        987654L);


        assertEquals(

                "Pin Set Sucessfully",

                result);


        verify(bankAccountRepository)

                .save(account);

    }


    @Test

    void testUpdatePinUserNotFound() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.empty());


        String result =

                bankAccountService.updatePin(

                        "test@gmail.com",

                        123456L);


        assertEquals(

                "Entered email doesn't exist",

                result);

    }


    @Test

    void testUpdateUpiIdSuccess() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                bankAccountService.updateUpiId(

                        "test@gmail.com",

                        "newupi@ezpay");


        assertEquals(

                "UPI Id Set Sucessfully",

                result);


        verify(bankAccountRepository)

                .save(account);

    }


    @Test

    void testAddBalanceSuccess() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result =

                bankAccountService.addBalance(

                        "test@gmail.com",

                        500.0);


        assertEquals(

                "Money Added Sucessfully",

                result);


        assertEquals(

                1500.0,

                account.getBalance());

    }


    @Test

    void testGetUserHeaderSuccess() {


        byte[] imageBytes = "profile".getBytes();


        account.setProfilePic(imageBytes);


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        UserHeaderDto dto =

                bankAccountService.getUserHeader(

                        "test@gmail.com");


        assertNotNull(dto);


        assertEquals(

                "Kumar",

                dto.getUserName());


        assertEquals(

                "USER1001",

                dto.getUserId());


        assertEquals(

                Base64.getEncoder()

                        .encodeToString(imageBytes),

                dto.getProfileImage());

    }


    @Test

    void testGetUserHeaderUserNotFound() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.empty());


        UserHeaderDto dto =

                bankAccountService.getUserHeader(

                        "test@gmail.com");


        assertEquals(null, dto);

    }


    @Test

    void testGetUserHeaderAccountNotFound() {


        when(userRepository.findByUserEmail("test@gmail.com"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.empty());


        UserHeaderDto dto =

                bankAccountService.getUserHeader(

                        "test@gmail.com");


        assertEquals(null, dto);

    }

}
 