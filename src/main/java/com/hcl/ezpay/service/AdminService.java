package com.hcl.ezpay.service;


import java.util.List;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.UserEntity;


public interface AdminService {


    List<UserEntity> getAllUsers();


    String activateUser(String userId);


    String blockUser(String userId);


    String addAmount(

            String userId,

            Double amount);


    AdminDashboardDto getDashboard();


}
 