package com.hcl.ezpay.service;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.UserRepository;


/**

* ============================================================================

* Admin Service Implementation

* ============================================================================

*

* This service implementation contains all business logic

* related to administrator operations within the EZPAY application.

*

* Features:

* - Retrieve All Users

* - Activate User Accounts

* - Block User Accounts

* - Add Money To User Accounts

* - Generate Admin Dashboard Statistics

*

* This class acts as the bridge between

* the Controller Layer and Repository Layer.

*

* ============================================================================

*/

@Service

public class AdminServiceImpl implements AdminService {


    /**

     * Repository dependency responsible for

     * user-related database operations.

     */

    @Autowired

    private UserRepository userRepository;


    /**

     * Repository dependency responsible for

     * bank account-related database operations.

     */

    @Autowired

    private BankAccountRepository bankAccountRepository;


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all registered users available

     * in the EZPAY application.

     *

     * Used by:

     * - Admin Dashboard

     * - User Management Module

     * - Administrative Reporting

     *

     * @return List of registered users

     */

    @Override

    public List<UserEntity> getAllUsers() {


        return userRepository.findAll();


    }


    /**

     * =========================================================================

     * Activate User

     * =========================================================================

     *

     * Activates a blocked or inactive user account.

     *

     * After activation:

     * - User becomes active

     * - User can access application services

     * - Login access is restored

     *

     * @param userId Unique User Identifier

     * @return Status message

     */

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


    /**

     * =========================================================================

     * Block User

     * =========================================================================

     *

     * Blocks an active user account.

     *

     * After blocking:

     * - User login is restricted

     * - User cannot access application services

     * - Account status becomes inactive

     *

     * @param userId Unique User Identifier

     * @return Status message

     */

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


    /**

     * =========================================================================

     * Add Amount

     * =========================================================================

     *

     * Credits money into a user's bank account.

     *

     * Validation Includes:

     * - User Verification

     * - Account Verification

     *

     * Used by administrators for:

     * - Account Maintenance

     * - Balance Adjustment

     * - Testing Purposes

     *

     * @param userId User Identifier

     * @param amount Amount To Be Added

     * @return Status message

     */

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


    /**

     * =========================================================================

     * Get Admin Dashboard Statistics

     * =========================================================================

     *

     * Retrieves summary information required

     * for the Admin Dashboard.

     *

     * Dashboard Statistics Include:

     * - Total Users

     * - Active Users

     * - Blocked Users

     * - Total Accounts

     *

     * @return AdminDashboardDto containing dashboard statistics

     */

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
 