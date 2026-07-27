package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.service.AdminService;


/**

* ============================================================================

* Admin Controller

* ============================================================================

*

* This controller handles all administrator operations

* within the EZPAY application.

*

* Features:

* - Dashboard Statistics

* - View All Users

* - Activate Users

* - Block Users

* - Add Money To User Accounts

*

* Acts as the API layer between frontend requests

* and admin service operations.

*

* ============================================================================

*/

@RestController

@RequestMapping("/admin")

@CrossOrigin(origins = "http://localhost:4200")

public class AdminController {


    /**

     * Service dependency responsible for

     * handling all admin related business logic.

     */

    @Autowired

    private AdminService adminService;


    /**

     * =========================================================================

     * Get Dashboard Information

     * =========================================================================

     *

     * Retrieves dashboard statistics for

     * the Administrator Dashboard.

     *

     * Dashboard Information Includes:

     * - Total Users

     * - Total Accounts

     * - Total Active Users

     * - Total Blocked Users

     * - Total Transactions

     *

     * @return AdminDashboardDto containing dashboard statistics

     */

    @GetMapping("/dashboard")

    public AdminDashboardDto getDashboard() {


        return adminService.getDashboard();


    }


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all users available in the system.

     *

     * Used by the Admin User Management page.

     *

     * @return List of registered users

     */

    @GetMapping("/users")

    public List<UserEntity> getAllUsers() {


        return adminService.getAllUsers();


    }


    /**

     * =========================================================================

     * Activate User

     * =========================================================================

     *

     * Activates a blocked user account.

     *

     * @param userId Unique User ID

     * @return Status message

     */

    @PutMapping("/activate/{userId}")

    public String activateUser(

            @PathVariable String userId) {


        return adminService.activateUser(userId);


    }


    /**

     * =========================================================================

     * Block User

     * =========================================================================

     *

     * Blocks an active user account.

     *

     * @param userId Unique User ID

     * @return Status message

     */

    @PutMapping("/block/{userId}")

    public String blockUser(

            @PathVariable String userId) {


        return adminService.blockUser(userId);


    }


    /**

     * =========================================================================

     * Add Amount

     * =========================================================================

     *

     * Credits money into a user's account.

     *

     * Used by administrator for testing,

     * account maintenance, and balance updates.

     *

     * @param userId User Identifier

     * @param amount Amount To Be Added

     *

     * @return Status message

     */

    @PostMapping("/addAmount")

    public String addAmount(

            @RequestParam String userId,

            @RequestParam Double amount) {


        return adminService.addAmount(

                userId,

                amount);


    }


}
 