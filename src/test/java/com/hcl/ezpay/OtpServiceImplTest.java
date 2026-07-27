package com.hcl.ezpay;


import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.verify;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;


import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import com.hcl.ezpay.service.OtpServiceImpl;


@ExtendWith(MockitoExtension.class)

//Total = 3 JUnit Test Cases

class OtpServiceImplTest {


    @Mock

    private JavaMailSender mailSender;


    @InjectMocks

    private OtpServiceImpl otpService;


    @BeforeEach

    void setUp() {


    }


    @Test

    void testGenerateOTP() {


        String otp = otpService.generateOTP();


        assertNotNull(otp);

        assertEquals(6, otp.length());

    }


    @Test

    void testSendOTP() {


        otpService.sendOTP(

                "test@gmail.com",

                "123456");


        verify(mailSender)

                .send(any(SimpleMailMessage.class));

    }


    @Test

    void testSendPaymentNotification() {


        otpService.sendPaymentNotification(

                "sender@gmail.com",

                "receiver@gmail.com",

                "SUCCESS");


        verify(mailSender)

                .send(any(SimpleMailMessage.class));

    }

}
 