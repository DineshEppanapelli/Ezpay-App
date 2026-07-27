package com.hcl.ezpay.controller;


import java.util.List;

import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import com.hcl.ezpay.dto.UserDashboardDto;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.service.UserServiceImpl;


/**

* ============================================================================

* User Controller

* ============================================================================

*

* This controller handles all user-related operations

* within the EZPAY application.

*

* Features:

* - User Registration

* - Registration OTP Verification

* - User Login

* - Login OTP Verification

* - Forgot Password

* - Password Reset

* - User Profile Management

* - User Dashboard Information

* - Retrieve All Users

*

* This controller acts as the API layer between

* frontend requests and user service business logic.

*

* ============================================================================

*/

@RestController

@RequestMapping("/users")

@CrossOrigin(origins = "http://localhost:4200")

public class UserController {


    /**

     * Service dependency responsible for

     * handling all user-related business operations.

     */

    @Autowired

    private UserServiceImpl userService;


    /**

     * =========================================================================

     * User Registration

     * =========================================================================

     *

     * Registers a new user in the system.

     *

     * Registration Process Includes:

     * - User Validation

     * - Password Encryption

     * - OTP Generation

     * - Email Verification Setup

     *

     * @param user User registration details

     * @return Registration status

     */

    @PostMapping("/register")

    public ResponseEntity<Boolean> createUser(

            @RequestBody UserEntity user) {


        return ResponseEntity.ok(

                userService.registerUser(user));

    }


    /**

     * =========================================================================

     * User Login

     * =========================================================================

     *

     * Authenticates the user using

     * email and password credentials.

     *

     * Validation Includes:

     * - Email Verification

     * - Password Verification

     * - Account Status Validation

     *

     * @param data Login credentials

     * @return Login status message

     */

    @PostMapping("/login")

    public String login(

            @RequestBody Map<String, String> data) {


        String email = data.get("email");

        String password = data.get("password");


        return userService.login(email, password);

    }


    /**

     * =========================================================================

     * Registration OTP Verification

     * =========================================================================

     *

     * Verifies OTP generated during

     * user registration.

     *

     * Upon successful verification:

     * - User account becomes active

     * - Registration process completes

     *

     * @param data Email and OTP details

     * @return Verification status message

     */

    @PostMapping("/registrationVerify")

    public String registrationVerifyOtp(

            @RequestBody Map<String, String> data) {


        String email = data.get("email");

        String otp = data.get("otp");


        return userService.registrationVerify(email, otp);

    }


    /**

     * =========================================================================

     * Login OTP Verification

     * =========================================================================

     *

     * Verifies OTP generated during

     * user login authentication.

     *

     * @param data Email and OTP details

     * @return Verification status message

     */

    @PostMapping("/loginVerify")

    public String loginVerifyOtp(

            @RequestBody Map<String, String> data) {


        String email = data.get("email");

        String otp = data.get("otp");


        return userService.loginVerify(email, otp);

    }


    /**

     * =========================================================================

     * Forgot Password

     * =========================================================================

     *

     * Initiates forgot password process

     * by sending an OTP to the user's

     * registered email address.

     *

     * @param data Email information

     * @return Status message

     */

    @PostMapping("/forgotPassword")

    public String forgotPassword(

            @RequestBody Map<String, String> data) {


        return userService.forgotPassword(

                data.get("email"));

    }


    /**

     * =========================================================================

     * Verify OTP And Reset Password

     * =========================================================================

     *

     * Verifies OTP and resets the user's

     * account password.

     *

     * Validation Includes:

     * - Email Verification

     * - OTP Verification

     * - Password Update

     *

     * @param data Email, OTP, and New Password

     * @return Password reset status message

     */

    @PostMapping("/verifyOtpAndResetPassword")

    public String verifyOtpAndResetPassword(

            @RequestBody Map<String, String> data) {


        String email = data.get("email");

        String otp = data.get("otp");

        String newPassword = data.get("newPassword");


        return userService.verifyOtpAndResetPassword(

                email,

                otp,

                newPassword);

    }


    /**

     * =========================================================================

     * Get User Profile

     * =========================================================================

     *

     * Retrieves complete profile information

     * for the specified user.

     *

     * Profile Details Include:

     * - Personal Information

     * - Contact Details

     * - Profile Image

     * - User Identification Details

     *

     * @param email User Email Address

     * @return User profile information

     */

    @GetMapping("/profile")

    public ResponseEntity<UserEntity> getProfile(

            @RequestParam String email) {


        return ResponseEntity.ok(

                userService.getProfile(email));

    }


    /**

     * =========================================================================

     * Update User Profile

     * =========================================================================

     *

     * Updates editable user profile details.

     *

     * Editable Fields Include:

     * - User Name

     * - Mobile Number

     * - Address

     *

     * @param user Updated profile information

     * @return Status message

     */

    @PutMapping("/update-profile")

    public ResponseEntity<String> updateProfile(

            @RequestBody UserEntity user) {


        return ResponseEntity.ok(

                userService.updateProfile(user));

    }


    /**

     * =========================================================================

     * Get User Dashboard

     * =========================================================================

     *

     * Retrieves dashboard information

     * associated with the logged-in user.

     *

     * Dashboard Information Includes:

     * - Account Balance

     * - Recent Activities

     * - Total Transactions

     * - User Statistics

     *

     * @param email User Email Address

     * @return User dashboard information

     */

    @GetMapping("/{email}")

    public UserDashboardDto getDashboard(

            @PathVariable String email) {


        return userService.getUserDashboard(email);

    }


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all users available

     * within the EZPAY application.

     *

     * Mainly used for:

     * - Administration

     * - Reporting

     * - User Management

     *

     * @return List of all registered users

     */

    @GetMapping

    public List<UserEntity> getUers() {


        return userService.getAllUsers();

    }

}
 