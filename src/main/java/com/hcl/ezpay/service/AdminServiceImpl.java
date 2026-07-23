package com.hcl.ezpay.service;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.UserRepository;


@Service

public class AdminServiceImpl implements AdminService {


    @Autowired

    private UserRepository userRepository;


    @Autowired

    private BankAccountRepository bankAccountRepository;


    @Override

    public List<UserEntity> getAllUsers() {


        return userRepository.findAll();


    }


    @Override

    public String activateUser(String userId) {


        UserEntity user =

                userRepository.findById(userId)

                        .orElseThrow(() ->

                                new RuntimeException("User Not Found"));


        user.setIsActive(true);


        userRepository.save(user);


        return "User Activated Successfully";


    }


    @Override

    public String blockUser(String userId) {


        UserEntity user =

                userRepository.findById(userId)

                        .orElseThrow(() ->

                                new RuntimeException("User Not Found"));


        user.setIsActive(false);


        userRepository.save(user);


        return "User Blocked Successfully";


    }


    @Override

    public String addAmount(

            String userId,

            Double amount) {


        UserEntity user =

                userRepository.findById(userId)

                        .orElseThrow(() ->

                                new RuntimeException("User Not Found"));


        BankAccountEntity account =

                bankAccountRepository

                        .findByUserId(user.getUserId())

                        .orElseThrow(() ->

                                new RuntimeException("Account Not Found"));


        account.setBalance(

                account.getBalance() + amount);


        bankAccountRepository.save(account);


        return "Amount Added Successfully";


    }


    @Override

    public AdminDashboardDto getDashboard() {


        long totalUsers =

                userRepository.count();


        long activeUsers =

                userRepository.countByIsActive(true);


        long blockedUsers =

                userRepository.countByIsActive(false);


        long totalAccounts =

                bankAccountRepository.count();


        AdminDashboardDto dto =

                new AdminDashboardDto();


        dto.setTotalUsers(totalUsers);

        dto.setActiveUsers(activeUsers);

        dto.setBlockedUsers(blockedUsers);

        dto.setTotalAccounts(totalAccounts);


        return dto;


    }


}
 