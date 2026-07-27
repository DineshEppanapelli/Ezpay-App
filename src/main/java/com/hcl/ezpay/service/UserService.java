package com.hcl.ezpay.service;


import java.util.List;


import com.hcl.ezpay.dto.UserDashboardDto;

import com.hcl.ezpay.entity.UserEntity;


/**

* ============================================================================

* User Service

* ============================================================================

*

* This service interface defines all user-related

* business operations within the EZPAY Digital Banking Application.

*

* Features:

* - User Registration

* - OTP Generation And Verification

* - User Authentication

* - Login Verification

* - Forgot Password Management

* - Password Reset

* - User Profile Management

* - User Dashboard Analytics

* - User Administration

*

* The implementation of this interface manages

* the complete user lifecycle and authentication

* workflow within the application.

*

* User Operations Include:

* - New User Registration

* - Account Verification

* - Login Authentication

* - Password Recovery

* - Profile Viewing

* - Profile Updates

* - Dashboard Data Retrieval

*

* ============================================================================

*/

public interface UserService {


    /**

     * =========================================================================

     * Register User

     * =========================================================================

     *

     * Registers a new user account in the system.

     *

     * Registration Process:

     * - Validates email uniqueness

     * - Encrypts password

     * - Generates unique user identifier

     * - Generates verification OTP

     * - Sends OTP to registered email

     * - Stores user information

     *

     * @param user User registration details

     * @return true if registration is successful,

     *         otherwise false

     */

    boolean registerUser(UserEntity user);


    /**

     * =========================================================================

     * Registration OTP Verification

     * =========================================================================

     *

     * Verifies the OTP generated during

     * the user registration process.

     *

     * Successful verification activates

     * the user account.

     *

     * @param email User registered email address

     * @param otp User entered OTP

     * @return Verification status message

     */

    String registrationVerify(

            String email,

            String otp);


    /**

     * =========================================================================

     * User Login

     * =========================================================================

     *

     * Authenticates user credentials and

     * initiates login verification by sending OTP.

     *

     * Validation Includes:

     * - Email Verification

     * - Password Verification

     * - Account Status Validation

     *

     * @param email User email address

     * @param password User password

     * @return Login status message

     */

    String login(

            String email,

            String password);


    /**

     * =========================================================================

     * Login OTP Verification

     * =========================================================================

     *

     * Verifies the OTP generated during

     * the login authentication process.

     *

     * Access to the application is granted

     * only after successful verification.

     *

     * @param email User email address

     * @param otp User entered OTP

     * @return Verification status message

     */

    String loginVerify(

            String email,

            String otp);


    /**

     * =========================================================================

     * Forgot Password

     * =========================================================================

     *

     * Initiates the password recovery process.

     *

     * An OTP is generated and sent to the

     * user's registered email address for verification.

     *

     * @param email User registered email address

     * @return Password recovery status message

     */

    String forgotPassword(

            String email);


    /**

     * =========================================================================

     * Forgot Password OTP Verification

     * =========================================================================

     *

     * Verifies the OTP generated during

     * the forgot password process.

     *

     * Upon successful verification,

     * the user becomes eligible to reset

     * the account password.

     *

     * @param email User registered email address

     * @param otp User entered OTP

     * @return Verification status message

     */

    String forgetPaswwordVerify(

            String email,

            String otp);


    /**

     * =========================================================================

     * Verify OTP And Reset Password

     * =========================================================================

     *

     * Verifies the provided OTP and updates

     * the user password with a new encrypted password.

     *

     * Security Measures:

     * - OTP Validation

     * - Password Encryption

     * - User Verification

     *

     * @param email User registered email address

     * @param otp Verified OTP

     * @param newPassword New password provided by user

     * @return Password reset status message

     */

    String verifyOtpAndResetPassword(

            String email,

            String otp,

            String newPassword);


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all registered users

     * available within the system.

     *

     * Primarily used for:

     * - Administration

     * - User Management

     * - Reporting

     *

     * @return List of registered users

     */

    List<UserEntity> getAllUsers();


    /**

     * =========================================================================

     * Get User Profile

     * =========================================================================

     *

     * Retrieves complete profile information

     * for a specific user.

     *

     * @param email User registered email address

     * @return User profile details

     */

    UserEntity getProfile(

            String email);


    /**

     * =========================================================================

     * Update User Profile

     * =========================================================================

     *

     * Updates user profile information

     * within the system.

     *

     * Information may include:

     * - Personal Details

     * - Contact Information

     * - Profile Preferences

     *

     * @param user Updated user information

     * @return Update status message

     */

    String updateProfile(

            UserEntity user);


    /**

     * =========================================================================

     * Get User Dashboard

     * =========================================================================

     *

     * Retrieves dashboard information

     * associated with the logged-in user.

     *

     * Dashboard Data May Include:

     * - Account Summary

     * - Available Balance

     * - Transaction Statistics

     * - Recent Activities

     * - Banking Insights

     *

     * @param email User registered email address

     * @return User dashboard information

     */

    UserDashboardDto getUserDashboard(

            String email);

}
 