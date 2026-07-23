package com.hcl.ezpay.service;

public interface OtpService {
	
	/**
     * Generates a random 6-digit OTP.
     *
     * @return Generated OTP
     */
    public String generateOTP();
 
    /**
     * Sends OTP to the specified email address.
     *
     * @param email Recipient email address
     * @param otp Generated OTP
     */
    public void sendOTP(String email, String otp);

}
