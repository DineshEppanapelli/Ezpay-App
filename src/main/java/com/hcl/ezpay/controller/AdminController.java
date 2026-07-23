package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.service.AdminService;


@RestController

@RequestMapping("/admin")

@CrossOrigin(origins = "http://localhost:4200")

public class AdminController {


    @Autowired

    private AdminService adminService;


    @GetMapping("/dashboard")

    public AdminDashboardDto getDashboard() {


        return adminService.getDashboard();


    }


    @GetMapping("/users")

    public List<UserEntity> getAllUsers() {


        return adminService.getAllUsers();


    }


    @PutMapping("/activate/{userId}")

    public String activateUser(

            @PathVariable String userId) {


        return adminService.activateUser(userId);


    }


    @PutMapping("/block/{userId}")

    public String blockUser(

            @PathVariable String userId) {


        return adminService.blockUser(userId);


    }


    @PostMapping("/addAmount")

    public String addAmount(

            @RequestParam String userId,

            @RequestParam Double amount) {


        return adminService.addAmount(

                userId,

                amount);


    }


}
 