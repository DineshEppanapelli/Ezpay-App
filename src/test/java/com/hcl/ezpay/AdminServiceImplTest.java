package com.hcl.ezpay;



import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;


import java.util.Arrays;

import java.util.List;

import java.util.Optional;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.UserRepository;
import com.hcl.ezpay.service.AdminServiceImpl;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)

//Total = 9 JUnit Test Cases

class AdminServiceImplTest {


    @Mock

    private UserRepository userRepository;


    @Mock

    private BankAccountRepository bankAccountRepository;


    @InjectMocks

    private AdminServiceImpl adminService;


    private UserEntity user;

    private BankAccountEntity account;


    @BeforeEach

    void setUp() {


        user = new UserEntity();

        user.setUserId("USER1001");

        user.setIsActive(true);


        account = new BankAccountEntity();

        account.setBalance(5000.0);

    }


    @Test

    void testGetAllUsers() {


        List<UserEntity> users = Arrays.asList(user);


        when(userRepository.findAll()).thenReturn(users);


        List<UserEntity> result = adminService.getAllUsers();


        assertEquals(1, result.size());

        assertEquals("USER1001", result.get(0).getUserId());


        verify(userRepository).findAll();

    }


    @Test

    void testActivateUser() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.of(user));


        String result = adminService.activateUser("USER1001");


        assertEquals("User Activated Successfully", result);

        assertEquals(true, user.getIsActive());


        verify(userRepository).save(user);

    }


    @Test

    void testActivateUser_UserNotFound() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.empty());


        RuntimeException exception = assertThrows(

                RuntimeException.class,

                () -> adminService.activateUser("USER1001"));


        assertEquals("User Not Found", exception.getMessage());

    }


    @Test

    void testBlockUser() {


        user.setIsActive(true);


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.of(user));


        String result = adminService.blockUser("USER1001");


        assertEquals("User Blocked Successfully", result);

        assertEquals(false, user.getIsActive());


        verify(userRepository).save(user);

    }


    @Test

    void testBlockUser_UserNotFound() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.empty());


        RuntimeException exception = assertThrows(

                RuntimeException.class,

                () -> adminService.blockUser("USER1001"));


        assertEquals("User Not Found", exception.getMessage());

    }


    @Test

    void testAddAmount() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.of(account));


        String result = adminService.addAmount("USER1001", 1000.0);


        assertEquals("Amount Added Successfully", result);

        assertEquals(6000.0, account.getBalance());


        verify(bankAccountRepository).save(account);

    }


    @Test

    void testAddAmount_UserNotFound() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.empty());


        RuntimeException exception = assertThrows(

                RuntimeException.class,

                () -> adminService.addAmount("USER1001", 1000.0));


        assertEquals("User Not Found", exception.getMessage());

    }


    @Test

    void testAddAmount_AccountNotFound() {


        when(userRepository.findById("USER1001"))

                .thenReturn(Optional.of(user));


        when(bankAccountRepository.findByUserId("USER1001"))

                .thenReturn(Optional.empty());


        RuntimeException exception = assertThrows(

                RuntimeException.class,

                () -> adminService.addAmount("USER1001", 1000.0));


        assertEquals("Account Not Found", exception.getMessage());

    }


    @Test

    void testGetDashboard() {


        when(userRepository.count()).thenReturn(100L);

        when(userRepository.countByIsActive(true)).thenReturn(80L);

        when(userRepository.countByIsActive(false)).thenReturn(20L);

        when(bankAccountRepository.count()).thenReturn(95L);


        AdminDashboardDto dto = adminService.getDashboard();


        assertEquals(100L, dto.getTotalUsers());

        assertEquals(80L, dto.getActiveUsers());

        assertEquals(20L, dto.getBlockedUsers());

        assertEquals(95L, dto.getTotalAccounts());

    }

}
 
