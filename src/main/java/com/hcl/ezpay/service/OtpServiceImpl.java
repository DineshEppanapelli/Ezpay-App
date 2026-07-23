package com.hcl.ezpay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class OtpServiceImpl implements OtpService{
	 /**
     * Mail sender used to send OTP emails.
     */
    @Autowired
    private JavaMailSender mailSender;
 
    /**
     * Generates a random 6-digit OTP.
     *
     * @return Generated OTP
     */
    public String generateOTP() {
        return String.valueOf((int) (Math.random() * 900000) + 100000);
    }
 
    /**
     * Sends OTP to the specified email address.
     *
     * @param email Recipient email address
     * @param otp Generated OTP
     */
    public void sendOTP(String email, String otp) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Your OTP Code");
        msg.setText("Your OTP is: " + otp);
        mailSender.send(msg);
    }
    
    public void sendPaymentNotification(String sendersEmail,String reciversEmail,String status){
    	SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(sendersEmail);
        msg.setSubject("Payment Notification From EZPAY Payment Banking");
        msg.setText("");
        mailSender.send(msg);
    	
    }

}
