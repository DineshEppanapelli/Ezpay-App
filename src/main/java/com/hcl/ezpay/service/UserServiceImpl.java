package com.hcl.ezpay.service;


import java.time.LocalDate;

import java.util.List;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.dto.UserDashboardDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.TransactionRepository;

import com.hcl.ezpay.repository.UserRepository;


/**

* ============================================================================

* User Service Implementation

* ============================================================================

*

* This service implementation handles all user-related

* business operations within the EZPAY Digital Banking Application.

*

* Features:

* - User Registration

* - Registration OTP Verification

* - User Login Authentication

* - Login OTP Verification

* - Forgot Password Management

* - Password Reset Functionality

* - Profile Management

* - Dashboard Analytics

* - User Notification Generation

*

* The service acts as a bridge between

* Controller Layer and Repository Layer while

* enforcing business validations and security rules.

*

* Security Features:

* - Password Encryption

* - OTP Based Authentication

* - User Verification

* - Account Status Validation

*

* ============================================================================

*/

@Service

public class UserServiceImpl implements UserService {


    /**

     * =========================================================================

     * User Repository

     * =========================================================================

     *

     * Repository responsible for performing

     * user-related database operations.

     */

    @Autowired

    private UserRepository userRepo;


    /**

     * =========================================================================

     * Password Encoder

     * =========================================================================

     *

     * Component used for securely encrypting

     * user passwords before storing them.

     */

    @Autowired

    private PasswordEncoder passwordEncoder;


    /**

     * =========================================================================

     * OTP Service

     * =========================================================================

     *

     * Service responsible for generating and

     * sending OTPs used during registration,

     * login and password recovery operations.

     */

    @Autowired

    private OtpServiceImpl otpServiceImpl;


    /**

     * =========================================================================

     * Bank Account Repository

     * =========================================================================

     *

     * Repository used to manage and retrieve

     * bank account information associated

     * with registered users.

     */

    @Autowired

    private BankAccountRepository bankAccountRepository;


    /**

     * =========================================================================

     * Transaction Repository

     * =========================================================================

     *

     * Repository responsible for retrieving

     * and managing transaction information.

     */

    @Autowired

    private TransactionRepository transactionRepository;


    /**

     * =========================================================================

     * Notification Service

     * =========================================================================

     *

     * Service responsible for generating

     * notifications related to user activities.

     */

    @Autowired

    private NotificationServiceImpl notificationService;


    /**

     * =========================================================================

     * Register User

     * =========================================================================

     *

     * Registers a new user account.

     *

     * Registration Flow:

     * - Validates email uniqueness

     * - Encrypts password

     * - Generates User ID

     * - Assigns role

     * - Generates OTP

     * - Sends OTP to registered email

     * - Stores user information

     *

     * @param user User registration details

     * @return true if registration successful,

     *         otherwise false

     */

    @Override

    public boolean registerUser(UserEntity user) {


        if (userRepo.existsByUserEmail(user.getUserEmail())) {

            return false;

        }


        String encodedPassword =

                passwordEncoder.encode(user.getUserPassword());


        user.setUserPassword(encodedPassword);


        Long seq = userRepo.getNextSequenceValue();

        String userId = "USER" + seq;


        user.setUserId(userId);

        user.setRegistrationDate(LocalDate.now());

        user.setRole("USER");

        user.setIsActive(true);


        String otp = otpServiceImpl.generateOTP();


        user.setOtp(otp);

        user.setVerified(false);


        otpServiceImpl.sendOTP(

                user.getUserEmail(),

                otp);


        userRepo.save(user);


        return true;

    }


    /**

     * =========================================================================

     * Registration Verification

     * =========================================================================

     *

     * Verifies the OTP generated during

     * user registration.

     *

     * Successful verification activates

     * the user account and generates

     * a welcome notification.

     *

     * @param email User email address

     * @param otp Entered OTP

     * @return Verification result message

     */

    @Override

    public String registrationVerify(

            String email,

            String otp) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return "Entered email doesn't exist";

        }


        if (user.getOtp().equals(otp)) {


            user.setVerified(true);


            userRepo.save(user);


            notificationService.saveNotification(

                    user.getUserId(),

                    "Account Created Sucessfully");


            return "Verified Successfully";

        }


        userRepo.deleteById(user.getUserId());


        return "Invalid OTP";

    }


    /**

     * =========================================================================

     * User Login

     * =========================================================================

     *

     * Authenticates user credentials and

     * initiates OTP-based login verification.

     *

     * Validation Includes:

     * - Email Verification

     * - Password Verification

     * - Account Status Check

     *

     * @param email User email address

     * @param password User password

     * @return Login status result

     */

    @Override

    public String login(

            String email,

            String password) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user != null) {


            System.out.println(user.getUserEmail());


            if (!user.getIsActive()) {

                return "Account Blocked!!";

            }


            if (passwordEncoder.matches(

                    password,

                    user.getUserPassword())) {


                String otp =

                        otpServiceImpl.generateOTP();


                user.setOtp(otp);

                user.setVerified(false);


                otpServiceImpl.sendOTP(

                        user.getUserEmail(),

                        otp);


                userRepo.save(user);


                return "OTP sent Successfully";


            } else {


                return "Password Invalid";

            }

        }


        return "Entered Email Does Not Exist!";

    }


    /**

     * =========================================================================

     * Login Verification

     * =========================================================================

     *

     * Verifies login OTP generated after

     * successful credential validation.

     *

     * Generates success or failure notifications

     * based on verification outcome.

     *

     * @param email User email address

     * @param otp Entered OTP

     * @return Verification result message

     */

    @Override

    public String loginVerify(

            String email,

            String otp) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return "User Not Found";

        }


        if (user.getOtp().equals(otp)) {


            user.setVerified(true);


            userRepo.save(user);


            notificationService.saveNotification(

                    user.getUserId(),

                    "Login Sucessfully");


            return "Verified Successfully";

        }


        notificationService.saveNotification(

                user.getUserId(),

                "Login Failed because of Invalid OTP");


        return "Invalid OTP";

    }


    /**

     * =========================================================================

     * Forgot Password

     * =========================================================================

     *

     * Initiates password recovery process.

     *

     * Generates a new OTP and sends

     * it to the registered email address.

     *

     * @param email User email address

     * @return Password recovery status

     */

    @Override

    public String forgotPassword(String email) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user != null) {


            String otp =

                    otpServiceImpl.generateOTP();


            user.setOtp(otp);

            user.setVerified(false);


            otpServiceImpl.sendOTP(

                    user.getUserEmail(),

                    otp);


            userRepo.save(user);


            return "OTP sent Successfully";

        }


        return "Entered Email Does Not Exist!";

    }


    /**

     * =========================================================================

     * Forgot Password Verification

     * =========================================================================

     *

     * Verifies OTP generated during

     * password recovery process.

     *

     * @param email User email address

     * @param otp Entered OTP

     * @return Verification result message

     */

    @Override

    public String forgetPaswwordVerify(

            String email,

            String otp) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return "User Not Found";

        }


        if (user.getOtp().equals(otp)) {


            user.setVerified(true);


            userRepo.save(user);


            notificationService.saveNotification(

                    user.getUserId(),

                    "Password Change Sucessfully");


            return "Verified Successfully";

        }


        return "Invalid OTP";

    }


    /**

     * =========================================================================

     * Verify OTP And Reset Password

     * =========================================================================

     *

     * Resets user password after

     * successful OTP validation.

     *

     * Security Steps:

     * - User Validation

     * - OTP Verification

     * - Password Encryption

     * - Password Update

     *

     * @param email User email address

     * @param otp User entered OTP

     * @param newPassword New password

     * @return Password reset status

     */

    @Override

    public String verifyOtpAndResetPassword(

            String email,

            String otp,

            String newPassword) {


        System.out.println("Entered Email : " + email);


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return "User Not Found";

        }


        if (!user.getOtp().equals(otp)) {

            return "Invalid OTP";

        }


        String encodedPassword =

                passwordEncoder.encode(newPassword);


        user.setUserPassword(encodedPassword);

        user.setVerified(true);

        user.setOtp(null);


        userRepo.save(user);


        return "Password Reset Successfully";

    }


    /**

     * =========================================================================

     * Get Profile

     * =========================================================================

     *

     * Retrieves complete profile information

     * of the specified user.

     *

     * @param email Registered email address

     * @return User profile details

     */

    @Override

    public UserEntity getProfile(String email) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(email);


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return null;

        }


        return user;

    }


    /**

     * =========================================================================

     * Update Profile

     * =========================================================================

     *

     * Updates user profile details such as:

     * - User Name

     * - Mobile Number

     * - Address

     *

     * @param updatedUser Updated profile information

     * @return Update status message

     */

    @Override

    public String updateProfile(

            UserEntity updatedUser) {


        Optional<UserEntity> optionalUser =

                userRepo.findByUserEmail(

                        updatedUser.getUserEmail());


        UserEntity user =

                optionalUser.orElse(null);


        if (user == null) {

            return "User Not Found";

        }


        user.setUserName(updatedUser.getUserName());

        user.setMobileNum(updatedUser.getMobileNum());

        user.setAddress(updatedUser.getAddress());


        userRepo.save(user);


        return "Profile Updated Successfully";

    }


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all users registered

     * within the EZPAY application.

     *

     * Primarily used by administrators

     * for monitoring and reporting.

     *

     * @return List of all users

     */

    @Override

    public List<UserEntity> getAllUsers() {

        return userRepo.findAll();

    }


    /**

     * =========================================================================

     * Get User Dashboard

     * =========================================================================

     *

     * Retrieves dashboard information

     * for the logged-in customer.

     *

     * Dashboard Includes:

     * - User Name

     * - Account Number

     * - IFSC Code

     * - UPI ID

     * - Account Balance

     * - Total Amount Sent

     * - Total Amount Received

     * - Total Successful Transactions

     *

     * @param email Registered user email

     * @return Dashboard information

     */

    @Override


    public UserDashboardDto getUserDashboard(String email) {


        UserEntity user = userRepo

                .findByUserEmail(email)

                .orElseThrow(() -> new RuntimeException("User not found"));


        BankAccountEntity account = bankAccountRepository

                .findByUserId(String.valueOf(user.getUserId()))

                .orElseThrow(() -> new RuntimeException("Bank account not found"));


        Long accountNumber = account.getAccountNumber();
        
        String ifscCode=account.getIfscCode();
        
        String upiId=account.getUpiId();


        List<TransactionEntity> sentTransactions =

                transactionRepository.findBySendersAccountNumber(accountNumber);


        List<TransactionEntity> receivedTransactions =

                transactionRepository.findByReciversAccountNumber(accountNumber);


        


        UserDashboardDto dto = new UserDashboardDto();


        dto.setUserName(account.getUserName());

        dto.setAccountNumber(account.getAccountNumber());
        dto.setIfscCode(ifscCode);
        dto.setUpiId(upiId);

        dto.setBalance(account.getBalance());

        dto.setTotalSent(sentTransactions.stream()

                .filter(tx ->

                    "SUCCESS".equalsIgnoreCase(tx.getStatus())

                    ||

                    "SUCESS".equalsIgnoreCase(tx.getStatus()

                ))

                .mapToDouble(TransactionEntity::getAmount)

                .sum()
         );

        dto.setTotalReceived(receivedTransactions.stream()
                .filter(tx ->
                    "SUCCESS".equalsIgnoreCase(tx.getStatus())
                    ||
                    "SUCESS".equalsIgnoreCase(tx.getStatus()
                )).mapToDouble(TransactionEntity::getAmount).sum()
         );

        dto.setTotalTransactions(
        	    sentTransactions.stream()
        	        .filter(tx ->"SUCCESS".equalsIgnoreCase(tx.getStatus())||"SUCESS".equalsIgnoreCase(tx.getStatus())
        	        ).count() + receivedTransactions.stream().filter(tx -> "SUCCESS".equalsIgnoreCase(tx.getStatus()) || "SUCESS".equalsIgnoreCase(tx.getStatus())).count());


        return dto;

    }
}
 