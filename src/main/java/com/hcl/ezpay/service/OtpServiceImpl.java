package com.hcl.ezpay.service;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;


/**

* ============================================================================

* OTP Service Implementation

* ============================================================================

*

* This service implementation handles all One-Time Password (OTP)

* generation and email delivery operations within the EZPAY

* Digital Banking Application.

*

* Features:

* - Generate Secure 6-Digit OTP

* - Send OTP To Registered Email Address

* - Send Payment Notifications

* - Support User Authentication Workflows

*

* The service utilizes Spring Mail functionality to

* communicate important authentication and transaction

* related information to users.

*

* Common Usage Scenarios:

* - User Registration Verification

* - Login Authentication

* - Password Reset Verification

* - Fund Transfer Notifications

* - Transaction Status Alerts

*

* ============================================================================

*/

@Service

public class OtpServiceImpl implements OtpService {


    /**

     * =========================================================================

     * Mail Sender

     * =========================================================================

     *

     * Spring Mail component responsible for sending

     * OTP and notification emails to users.

     */

    @Autowired

    private JavaMailSender mailSender;


    /**

     * =========================================================================

     * Generate OTP

     * =========================================================================

     *

     * Generates a secure random 6-digit One-Time Password (OTP)

     * which can be used for user verification and authentication.

     *

     * The generated OTP is generally used for:

     * - User Login Verification

     * - Account Registration

     * - Password Reset Validation

     * - Transaction Authorization

     *

     * @return Generated 6-digit OTP as String

     */

    @Override

    public String generateOTP() {

        return String.valueOf((int) (Math.random() * 900000) + 100000);

    }


    /**

     * =========================================================================

     * Send OTP

     * =========================================================================

     *

     * Sends the generated One-Time Password (OTP)

     * to the specified user email address.

     *

     * This email helps users complete secure

     * authentication and verification processes.

     *

     * @param email Recipient Email Address

     * @param otp Generated OTP Code

     */

    @Override

    public void sendOTP(String email, String otp) {


        SimpleMailMessage msg = new SimpleMailMessage();


        msg.setTo(email);

        msg.setSubject("Your OTP Code");

        msg.setText("Your OTP is: " + otp);


        mailSender.send(msg);

    }


    /**

     * =========================================================================

     * Send Payment Notification

     * =========================================================================

     *

     * Sends a payment status notification email

     * to the sender after a transaction is processed.

     *

     * This notification provides transaction status

     * information such as:

     * - Payment Successful

     * - Payment Failed

     * - Payment Pending

     *

     * The notification helps users stay informed

     * about fund transfer activities within the

     * EZPAY Banking Application.

     *

     * @param sendersEmail Sender's Registered Email Address

     * @param reciversEmail Receiver's Registered Email Address

     * @param status Transaction Status

     */

    public void sendPaymentNotification(

            String sendersEmail,

            String reciversEmail,

            String status) {


        SimpleMailMessage msg = new SimpleMailMessage();


        msg.setTo(sendersEmail);

        msg.setSubject("Payment Notification From EZPAY Digital Banking");


        msg.setText(

                "Dear Customer,\n\n" +

                "Your payment transaction has been processed.\n\n" +

                "Receiver Email : " + reciversEmail + "\n" +

                "Transaction Status : " + status + "\n\n" +

                "Thank you for banking with EZPAY.\n\n" +

                "Regards,\n" +

                "EZPAY Digital Banking Team");


        mailSender.send(msg);

    }

}
 