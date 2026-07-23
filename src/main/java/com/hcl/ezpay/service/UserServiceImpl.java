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
* Service implementation class for user-related operations.
*
* Handles:
* - User Registration
* - Registration OTP Verification
* - User Login
* - Login OTP Verification
* - Forgot Password
* - Password Reset
* - Fetching User Information
*
* This class acts as a bridge between Controller and Repository layers.
*
* @author HCL
* @version 1.0
*/
@Service
public class UserServiceImpl implements UserService {
 
    /**
     * Repository used for user database operations.
     */
    @Autowired
    private UserRepository userRepo;
 
    /**
     * Password encoder used to encrypt user passwords.
     */
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private OtpServiceImpl otpServiceImpl;
    
    @Autowired

    private BankAccountRepository bankAccountRepository;


    @Autowired

    private TransactionRepository transactionRepository;
   
    
    @Autowired
    private NotificationServiceImpl notificationService;
 
    /**
     * Registers a new user.
     *
     * Steps:
     * 1. Check if email already exists.
     * 2. Encode password.
     * 3. Generate User ID.
     * 4. Assign role and registration date.
     * 5. Generate OTP.
     * 6. Send OTP to email.
     * 7. Save user details.
     *
     * @param user User registration details
     * @return true if registration successful, otherwise false
     */
    public boolean registerUser(UserEntity user) {
 
        if (userRepo.existsByUserEmail(user.getUserEmail())) {
            return false;
        }
        
 
        String encodedPassword = passwordEncoder.encode(user.getUserPassword());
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
 
        otpServiceImpl.sendOTP(user.getUserEmail(), otp);
 
        userRepo.save(user);
 
        return true;
    }
 
    /**
     * Verifies OTP during user registration.
     *
     * @param email User email address
     * @param otp Entered OTP
     * @return Verification result message
     */
    public String registrationVerify(String email, String otp) {
 
        Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
 
        if (user == null) {
            return "Entered email doesn't exist";
        }
 
        if (user.getOtp().equals(otp)) {
            user.setVerified(true);
            userRepo.save(user);
            notificationService.saveNotification(user.getUserId(), "Account Created Sucessfully");
            return "Verified Successfully";
        }
 
        userRepo.deleteById(user.getUserId());
 
        return "Invalid OTP";
    }
 
    /**
     * Authenticates user credentials and sends login OTP.
     *
     * @param email User email address
     * @param password User password
     * @return Login status message
     */
    public String login(String email, String password) {

        Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
     
        
 
        if (user != null) {
        	System.out.println(user.getUserEmail());
        	if(!user.getIsActive()) {
        		return "Account Blocked!!";
        	}
 
            if (passwordEncoder.matches(password, user.getUserPassword())) {
 
                String otp = otpServiceImpl.generateOTP();
 
                user.setOtp(otp);
                user.setVerified(false);
 
                otpServiceImpl.sendOTP(user.getUserEmail(), otp);
 
                userRepo.save(user);
 
                return "OTP sent Successfully";
 
            } else {
                return "Password Invalid";
            }
        }
 
        return "Entered Email Does Not Exist!";
    }
 
    /**
     * Verifies login OTP after successful credential validation.
     *
     * @param email User email address
     * @param otp Entered OTP
     * @return Verification result message
     */
    public String loginVerify(String email, String otp) {
 
        Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
 
        if (user == null) {
            return "User Not Found";
        }
 
        if (user.getOtp().equals(otp)) {
            user.setVerified(true);
            userRepo.save(user);
            notificationService.saveNotification(user.getUserId(), "Login Sucessfully");
            return "Verified Successfully";
        }
        notificationService.saveNotification(user.getUserId(), "Login Failed because of Invalid OTP");

        return "Invalid OTP";
    }
 
    /**
     * Initiates forgot password process.
     *
     * Generates OTP and sends it to the user's registered email.
     *
     * @param email User email address
     * @return Status message
     */
    public String forgotPassword(String email) {
 
        Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
 
        if (user != null) {
 
            String otp = otpServiceImpl.generateOTP();
 
            user.setOtp(otp);
            user.setVerified(false);
 
            otpServiceImpl.sendOTP(user.getUserEmail(), otp);
 
            userRepo.save(user);
 
            return "OTP sent Successfully";
        }
 
        return "Entered Email Does Not Exist!";
    }
 
    /**
     * Verifies forgot password OTP.
     *
     * @param email User email address
     * @param otp Entered OTP
     * @return Verification result message
     */
    public String forgetPaswwordVerify(String email, String otp) {
 
        Optional<UserEntity> optionalUser = userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
 
        if (user == null) {
            return "User Not Found";
        }
 
        if (user.getOtp().equals(otp)) {
 
            user.setVerified(true);
            userRepo.save(user);
            notificationService.saveNotification(user.getUserId(), "Password Change Sucessfully");

 
            return "Verified Successfully";
        }
 
        return "Invalid OTP";
    }
 
    /**
     * Resets user password after OTP verification.
     *
     * Steps:
     * 1. Validate email.
     * 2. Verify OTP.
     * 3. Encode new password.
     * 4. Update user password.
     * 5. Clear OTP.
     * 6. Save updated user information.
     *
     * @param email User email address
     * @param otp User entered OTP
     * @param newPassword New password provided by user
     * @return Password reset status message
     */
    public String verifyOtpAndResetPassword(
            String email,
            String otp,
            String newPassword) {
 
        System.out.println("Entered Email : " + email);
 
        Optional<UserEntity> optionalUser =
                userRepo.findByUserEmail(email);
 
        UserEntity user = optionalUser.orElse(null);
 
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
    
    @Override

    public UserEntity getProfile(String email) {

        Optional<UserEntity> optionalUser =userRepo.findByUserEmail(email);
        UserEntity user = optionalUser.orElse(null);

        if(user == null) {
            return null;
        }

        return user;

    }
    
    @Override

    public String updateProfile(UserEntity updatedUser) {

        Optional<UserEntity> optionalUser =userRepo.findByUserEmail( updatedUser.getUserEmail());

        UserEntity user =optionalUser.orElse(null);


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
     * Retrieves all registered users from the database.
     *
     * @return List of all users
     */
    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }
    
    
    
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

                ))

                .mapToDouble(TransactionEntity::getAmount)

                .sum()
         );

        dto.setTotalTransactions(


        	    sentTransactions.stream()

        	        .filter(tx ->

        	            "SUCCESS".equalsIgnoreCase(tx.getStatus())

        	            ||

        	            "SUCESS".equalsIgnoreCase(tx.getStatus())

        	        )

        	        .count()


        	    +


        	    receivedTransactions.stream()

        	        .filter(tx ->

        	            "SUCCESS".equalsIgnoreCase(tx.getStatus())

        	            ||

        	            "SUCESS".equalsIgnoreCase(tx.getStatus())

        	        )

        	        .count()
        	 );


        return dto;

    }
}
 