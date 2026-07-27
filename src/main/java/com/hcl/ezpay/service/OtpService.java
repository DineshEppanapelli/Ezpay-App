package com.hcl.ezpay.service;


/**

* ============================================================================

* OTP Service

* ============================================================================

*

* This service interface defines all One-Time Password (OTP)

* related operations within the EZPAY Digital Banking Application.

*

* Features:

* - Generate Secure OTP

* - Send OTP To Registered Email Address

* - Support User Verification Processes

*

* The implementation of this interface is responsible for

* creating and delivering temporary verification codes

* used for authentication and security validation.

*

* Common OTP Usage Scenarios:

* - User Registration Verification

* - User Login Authentication

* - Password Reset Verification

* - Transaction Authorization

* - Sensitive Account Updates

*

* ============================================================================

*/

public interface OtpService {


    /**

     * =========================================================================

     * Generate OTP

     * =========================================================================

     *

     * Generates a secure random 6-digit One-Time Password (OTP)

     * for user verification and authentication purposes.

     *

     * The generated OTP is typically used for:

     * - Account Verification

     * - Login Authentication

     * - Password Reset Validation

     * - Transaction Confirmation

     *

     * @return Generated 6-digit OTP

     */

    String generateOTP();


    /**

     * =========================================================================

     * Send OTP

     * =========================================================================

     *

     * Sends the generated OTP to the specified email address.

     *

     * This method is responsible for delivering the OTP

     * through the configured email notification system.

     *

     * The OTP is generally sent for:

     * - User Identity Verification

     * - Login Validation

     * - Password Recovery

     * - Secure Banking Transactions

     *

     * @param email Recipient Email Address

     * @param otp Generated One-Time Password

     */

    void sendOTP(

            String email,

            String otp);

}
 