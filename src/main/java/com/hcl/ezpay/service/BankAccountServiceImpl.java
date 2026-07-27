package com.hcl.ezpay.service;


import java.util.Base64;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;


import com.hcl.ezpay.dto.UserHeaderDto;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.UserRepository;


/**

* ============================================================================

* Bank Account Service Implementation

* ============================================================================

*

* This service implementation contains all business logic

* related to bank account management within the EZPAY application.

*

* Features:

* - Bank Account Creation

* - UPI PIN Management

* - UPI ID Management

* - Account Balance Management

* - User Header Information Retrieval

*

* This class acts as the bridge between

* the Controller Layer and Repository Layer.

*

* ============================================================================

*/

@Service

public class BankAccountServiceImpl implements BankAccountService {


    /**

     * Repository dependency responsible for

     * bank account-related database operations.

     */

    @Autowired

    private BankAccountRepository bankAccountRepository;


    /**

     * Repository dependency responsible for

     * user-related database operations.

     */

    @Autowired

    private UserRepository userRepository;


    /**

     * =========================================================================

     * Create Bank Account

     * =========================================================================

     *

     * Creates a new bank account for a user.

     *

     * Process Includes:

     * - User Validation

     * - Account Creation

     * - Account Number Generation

     * - IFSC Assignment

     * - UPI Registration

     * - Profile Image Storage

     *

     * @param email User Email Address

     * @param userName User Name

     * @param adharNumber Aadhaar Number

     * @param panNumber PAN Number

     * @param upiId UPI ID

     * @param pin UPI PIN

     * @param file Profile Picture

     * @return Account creation status message

     */

    @Override

    public String createBankAccount(


            String email,


            String userName,


            String adharNumber,


            String panNumber,


            String upiId,


            Long pin,


            MultipartFile file) {


        try {


            Optional<UserEntity> optionalUser =

                    userRepository.findByUserEmail(email);


            if (!optionalUser.isPresent()) {


                return "User not found";

            }


            UserEntity user = optionalUser.get();


            BankAccountEntity entity =

                    new BankAccountEntity();


            entity.setUserId(user.getUserId());

            entity.setUserName(userName);

            entity.setAdharNumber(adharNumber);

            entity.setPanNumber(panNumber);

            entity.setUpiId(upiId);

            entity.setPin(pin);


            entity.setAccountNumber(

                    bankAccountRepository.getNextAccountNumber());


            entity.setIfscCode("EZPYN001234");

            entity.setBranchName("EZPAY MAIN");

            entity.setBalance(0);


            entity.setProfilePic(file.getBytes());


            bankAccountRepository.save(entity);


            return "Account Created Successfully";


        } catch (Exception e) {


            return "Error creating account";

        }

    }


    /**

     * =========================================================================

     * Update UPI PIN

     * =========================================================================

     *

     * Updates the UPI PIN associated

     * with a user's bank account.

     *

     * Validation Includes:

     * - User Verification

     * - Account Verification

     *

     * @param email User Email Address

     * @param pin New UPI PIN

     * @return Status message

     */

    @Override

    public String updatePin(String email, long pin) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        UserEntity user = optionalUser.orElse(null);


        if (user == null) {


            return "Entered email doesn't exist";

        }


        Optional<BankAccountEntity> optionalBankAccountEntity =

                bankAccountRepository.findByUserId(user.getUserId());


        BankAccountEntity bankAccountEntity =

                optionalBankAccountEntity.orElse(null);


        if (bankAccountEntity == null) {


            return "User Didn't have Account";

        }


        bankAccountEntity.setPin(pin);


        bankAccountRepository.save(bankAccountEntity);


        return "Pin Set Sucessfully";

    }


    /**

     * =========================================================================

     * Update UPI ID

     * =========================================================================

     *

     * Updates the registered UPI ID

     * linked to a user's bank account.

     *

     * Validation Includes:

     * - User Verification

     * - Account Verification

     *

     * @param email User Email Address

     * @param upiId New UPI ID

     * @return Status message

     */

    @Override

    public String updateUpiId(String email, String upiId) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        UserEntity user = optionalUser.orElse(null);


        if (user == null) {


            return "Entered email doesn't exist";

        }


        Optional<BankAccountEntity> optionalBankAccountEntity =

                bankAccountRepository.findByUserId(user.getUserId());


        BankAccountEntity bankAccountEntity =

                optionalBankAccountEntity.orElse(null);


        if (bankAccountEntity == null) {


            return "User Didn't have Account";

        }


        bankAccountEntity.setUpiId(upiId);


        bankAccountRepository.save(bankAccountEntity);


        return "UPI Id Set Sucessfully";

    }


    /**

     * =========================================================================

     * Add Balance

     * =========================================================================

     *

     * Credits money into a user's

     * bank account balance.

     *

     * Validation Includes:

     * - User Verification

     * - Account Verification

     *

     * @param email User Email Address

     * @param amount Amount To Be Added

     * @return Status message

     */

    @Override

    public String addBalance(String email, double amount) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        UserEntity user = optionalUser.orElse(null);


        if (user == null) {


            return "Entered email doesn't exist";

        }


        Optional<BankAccountEntity> optionalBankAccountEntity =

                bankAccountRepository.findByUserId(user.getUserId());


        BankAccountEntity bankAccountEntity =

                optionalBankAccountEntity.orElse(null);


        if (bankAccountEntity == null) {


            return "User Didn't have Account";

        }


        bankAccountEntity.setBalance(

                bankAccountEntity.getBalance() + amount);


        bankAccountRepository.save(bankAccountEntity);


        return "Money Added Sucessfully";

    }


    /**

     * =========================================================================

     * Get User Header Information

     * =========================================================================

     *

     * Retrieves user header details required

     * by dashboard and profile pages.

     *

     * Information Includes:

     * - User Name

     * - User ID

     * - Profile Image

     *

     * Profile image is converted into

     * Base64 format before sending.

     *

     * @param email User Email Address

     * @return UserHeaderDto containing header information

     */

    @Override

    public UserHeaderDto getUserHeader(String email) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        if (!optionalUser.isPresent()) {


            return null;

        }


        UserEntity user = optionalUser.get();


        Optional<BankAccountEntity> optionalAccount =

                bankAccountRepository.findByUserId(user.getUserId());


        if (!optionalAccount.isPresent()) {


            return null;

        }


        BankAccountEntity account =

                optionalAccount.get();


        UserHeaderDto dto =

                new UserHeaderDto();


        dto.setUserName(account.getUserName());


        dto.setUserId(user.getUserId());


        if (account.getProfilePic() != null) {


            dto.setProfileImage(

                    Base64.getEncoder()

                            .encodeToString(account.getProfilePic()));

        }


        return dto;

    }


}
 