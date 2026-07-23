package com.hcl.ezpay.service;
 
import java.util.List;

import com.hcl.ezpay.dto.UserDashboardDto;
import com.hcl.ezpay.entity.UserEntity;
 
/**
* Service interface for user-related operations.
*
* This interface defines the business logic methods
* required for:
* - User Registration
* - OTP Generation and Verification
* - User Login
* - Forgot Password
* - Password Reset
* - User Management
*
* The implementation of these methods is provided
* in the UserServiceImpl class.
*
* @author HCL
* @version 1.0
*/
public interface UserService {
 
    
 
    /**
     * Registers a new user in the system.
     *
     * Steps:
     * 1. Validates email uniqueness.
     * 2. Encodes password.
     * 3. Generates user ID.
     * 4. Generates OTP.
     * 5. Sends OTP through email.
     * 6. Stores user details.
     *
     * @param user User registration details
     * @return true if registration successful,
     *         otherwise false
     */
    public boolean registerUser(UserEntity user);
 
    /**
     * Verifies registration OTP.
     *
     * @param email User email address
     * @param otp User entered OTP
     * @return Verification status message
     */
    public String registrationVerify(String email, String otp);
 
    /**
     * Authenticates user credentials and sends OTP.
     *
     * @param email User email address
     * @param password User password
     * @return Login status message
     */
    public String login(String email, String password);
 
    /**
     * Verifies OTP generated during login.
     *
     * @param email User email address
     * @param otp User entered OTP
     * @return Verification status message
     */
    public String loginVerify(String email, String otp);
 
    /**
     * Starts forgot password process.
     *
     * Generates an OTP and sends it to the
     * registered email address.
     *
     * @param email User email address
     * @return Status message
     */
    public String forgotPassword(String email);
 
    /**
     * Verifies OTP sent during forgot password process.
     *
     * @param email User email address
     * @param otp User entered OTP
     * @return Verification status message
     */
    public String forgetPaswwordVerify(String email, String otp);
 
    /**
     * Resets user password after successful
     * OTP verification.
     *
     * @param email User email address
     * @param otp User entered OTP
     * @param newPassword New password
     * @return Password reset status message
     */
    public String verifyOtpAndResetPassword(
            String email,
            String otp,
            String newPassword);
 
    /**
     * Retrieves all registered users from the database.
     *
     * @return List of all users
     */
    public List<UserEntity> getAllUsers();
    
    UserEntity getProfile(String email);
    
    String updateProfile(UserEntity user);
    
    public UserDashboardDto getUserDashboard(String email);
}
 