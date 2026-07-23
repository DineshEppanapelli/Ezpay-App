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
* REST Controller for handling user-related operations.
*
* This controller exposes APIs for:
* - User Registration
* - Registration OTP Verification
* - User Login
* - Login OTP Verification
* - Forgot Password
* - Password Reset
* - Fetching User Information
*
* All requests are mapped under "/users".
*
* @author HCL
* @version 1.0
*/
@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
 
    /**
     * Service layer used to perform user-related business operations.
     */
    @Autowired
    private UserServiceImpl userService;
 
    /**
     * Registers a new user.
     *
     * Endpoint:
     * POST /users/register
     *
     * @param user User registration details
     * @return true if registration is successful,
     *         otherwise false
     */
    @PostMapping("/register")
    public ResponseEntity<Boolean> createUser(@RequestBody UserEntity user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }
 
    /**
     * Authenticates user credentials and sends OTP.
     *
     * Endpoint:
     * POST /users/login
     *
     * Request Body:
     * {
     *   "email":"user@gmail.com",
     *   "password":"password123"
     * }
     *
     * @param data Request body containing email and password
     * @return Login status message
     */
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> data) {
 
        String email = data.get("email");
        String password = data.get("password");
 
        return userService.login(email, password);
    }
 
    /**
     * Verifies OTP during user registration.
     *
     * Endpoint:
     * POST /users/registrationVerify
     *
     * Request Body:
     * {
     *   "email":"user@gmail.com",
     *   "otp":"123456"
     * }
     *
     * @param data Request body containing email and OTP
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
     * Verifies OTP generated during login.
     *
     * Endpoint:
     * POST /users/loginVerify
     *
     * Request Body:
     * {
     *   "email":"user@gmail.com",
     *   "otp":"123456"
     * }
     *
     * @param data Request body containing email and OTP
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
     * Sends OTP for forgot password process.
     *
     * Endpoint:
     * POST /users/forgotPassword
     *
     * Request Body:
     * {
     *   "email":"user@gmail.com"
     * }
     *
     * @param data Request body containing email
     * @return Status message
     */
    @PostMapping("/forgotPassword")
    public String forgotPassword(
            @RequestBody Map<String, String> data) {
 
        return userService.forgotPassword(data.get("email"));
    }
 
    /**
     * Verifies OTP and resets the user's password.
     *
     * Endpoint:
     * POST /users/verifyOtpAndResetPassword
     *
     * Request Body:
     * {
     *   "email":"user@gmail.com",
     *   "otp":"123456",
     *   "newPassword":"NewPassword123"
     * }
     *
     * @param data Request body containing email,
     *             OTP, and new password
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
    
    @GetMapping("/profile")

    public ResponseEntity<UserEntity> getProfile(

            @RequestParam String email) {


        return ResponseEntity.ok(

                userService.getProfile(email));

    }
    
    
    @PutMapping("/update-profile")

    public ResponseEntity<String> updateProfile(

            @RequestBody UserEntity user) {


        return ResponseEntity.ok(

                userService.updateProfile(user));

    }
     
    @GetMapping("/{email}")

    public UserDashboardDto getDashboard(@PathVariable String email) {


        return userService.getUserDashboard(email);

    }
     
 
    /**
     * Retrieves all registered users.
     *
     * Endpoint:
     * GET /users
     *
     * @return List of all users
     */
    @GetMapping
    public List<UserEntity> getUers() {
        return userService.getAllUsers();
    }
}
 