package com.hcl.ezpay.service;


import java.time.LocalDateTime;

import java.util.List;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.dto.AdminTransactionDTO;

import com.hcl.ezpay.dto.TransactionDTO;

import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.entity.UserEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.TransactionRepository;

import com.hcl.ezpay.repository.UserRepository;


/**

* ============================================================================

* Transaction Service Implementation

* ============================================================================

*

* This service implementation manages all transaction-related

* business operations within the EZPAY Digital Banking Application.

*

* Responsibilities:

* - Process Bank Transfers

* - Process UPI Payments

* - Maintain Transaction History

* - Validate Account Credentials

* - Update Account Balances

* - Generate Transaction Records

* - Send User Notifications

* - Provide Transaction Reports

*

* The service ensures secure and reliable money transfer

* operations while maintaining transaction audit trails.

*

* Supported Transaction Types:

* - Bank Account Transfers

* - UPI Transfers

* - Credit Transactions

* - Debit Transactions

*

* ============================================================================

*/

@Service

public class TransactionServiceImpl implements TransactionService {


    /**

     * =========================================================================

     * Transaction Repository

     * =========================================================================

     *

     * Repository used to perform transaction-related

     * database operations.

     */

    @Autowired

    private TransactionRepository transactionRepository;


    /**

     * =========================================================================

     * Bank Account Repository

     * =========================================================================

     *

     * Repository used to access and manage

     * customer bank account information.

     */

    @Autowired

    private BankAccountRepository bankAccountRepository;


    /**

     * =========================================================================

     * User Repository

     * =========================================================================

     *

     * Repository used to retrieve and manage

     * user-related information.

     */

    @Autowired

    private UserRepository userRepository;


    /**

     * =========================================================================

     * Notification Service

     * =========================================================================

     *

     * Service responsible for generating

     * user notifications regarding transactions.

     */

    @Autowired

    private NotificationServiceImpl notificationService;


    /**

     * =========================================================================

     * Save Transaction

     * =========================================================================

     *

     * Creates and stores a transaction record

     * with a unique transaction ID and timestamp.

     *

     * @param transaction Transaction information

     * @return Success message

     */

    @Override

    public String saveTransaction(TransactionEntity transaction) {


        transaction.setTransactionId("TXN" + System.currentTimeMillis());

        transaction.setPaymentTime(LocalDateTime.now());


        transactionRepository.save(transaction);


        return "Transaction Saved Successfully";

    }


    /**

     * =========================================================================

     * Get All Transactions

     * =========================================================================

     *

     * Retrieves all transaction records from

     * the database.

     *

     * Primarily used by administrators

     * for monitoring and reporting.

     *

     * @return List of all transactions

     */

    @Override

    public List<TransactionEntity> getAllTransactions() {


        return transactionRepository.findAll();

    }


    /**

     * =========================================================================

     * Get Transactions By Account Number

     * =========================================================================

     *

     * Retrieves all debit and credit transactions

     * associated with a customer account.

     *

     * @param accountNumber Customer account number

     * @return List of matching transactions

     */

    @Override

    public List<TransactionEntity> getTransactionsByAccountNumber(

            Long accountNumber) {


        return transactionRepository

                .findBySendersAccountNumberOrReciversAccountNumber(

                        accountNumber,

                        accountNumber);

    }


    /**

     * =========================================================================

     * Send Money By Bank Transfer

     * =========================================================================

     *

     * Performs an account-to-account money transfer

     * using account number and IFSC code.

     *

     * Validation Includes:

     * - User Verification

     * - Account Verification

     * - Transaction PIN Validation

     * - Balance Verification

     * - Self Transfer Validation

     *

     * Transaction Outcome:

     * - Updates balances

     * - Creates transaction record

     * - Sends notifications

     *

     * @param email Customer email

     * @param accountNum Receiver account number

     * @param ifscCode Receiver IFSC code

     * @param amount Transfer amount

     * @param pin Transaction PIN

     * @return Transaction status message

     */

    @Override

    public String sendMoneyByBankTransfer(

            String email,

            long accountNum,

            String ifscCode,

            double amount,

            long pin) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        UserEntity user = optionalUser.orElse(null);


        if (user == null) {

            return "Entered email doesn't exist";

        }


        Optional<BankAccountEntity> optionalSendersBankData =

                bankAccountRepository.findByUserId(user.getUserId());


        BankAccountEntity sendersBankData =

                optionalSendersBankData.orElse(null);


        Optional<BankAccountEntity> optionalReciversBankData =

                bankAccountRepository

                        .findByAccountNumberAndIfscCode(

                                accountNum,

                                ifscCode);


        BankAccountEntity reciversBankData =

                optionalReciversBankData.orElse(null);


        TransactionEntity transaction =

                new TransactionEntity();


        if (sendersBankData == null) {

            return "User Didn't have Account";

        }


        if (sendersBankData.getPin() != pin) {

            return "Entered Pin is Invalid";

        }


        if (reciversBankData != null) {


            if (sendersBankData.getAccountNumber()

                    == reciversBankData.getAccountNumber()) {


                return "Self Transfer Not Available";

            }


            transaction.setSendersAccountNumber(

                    sendersBankData.getAccountNumber());


            transaction.setReciversAccountNumber(

                    reciversBankData.getAccountNumber());


            transaction.setSendersName(

                    sendersBankData.getUserName());


            transaction.setReciversName(

                    reciversBankData.getUserName());


            transaction.setPaymentMethod(

                    "Bank Transfer");


            transaction.setTransactionType(

                    "TRANSFERED");


            transaction.setAmount(amount);


            transaction.setSenderUpiId(

                    sendersBankData.getUpiId());


            transaction.setReciversUpiId(

                    reciversBankData.getUpiId());


            if (amount > sendersBankData.getBalance()) {


                transaction.setStatus("FAILED");

                transaction.setRemarks("Insufficent Balance");


                saveTransaction(transaction);


                notificationService.saveNotification(

                        user.getUserId(),

                        "Money Sent fail due to Insufficent Balance");


                notificationService.saveNotification(

                        reciversBankData.getUserId(),

                        "Money Recive fail due to Insufficent Balance");


                return "Insufficent Balance";

            } else {


                sendersBankData.setBalance(

                        sendersBankData.getBalance() - amount);


                reciversBankData.setBalance(

                        reciversBankData.getBalance() + amount);


                bankAccountRepository.save(

                        sendersBankData);


                bankAccountRepository.save(

                        reciversBankData);


                transaction.setStatus("SUCESS");

                transaction.setRemarks(

                        "PAYMENT TRANSFERED SUCESSFULLY");


                saveTransaction(transaction);


                notificationService.saveNotification(

                        user.getUserId(),

                        "Money sent Sucessfully using Bank Transfer \nAmount:- ₹"

                                + amount);


                notificationService.saveNotification(

                        reciversBankData.getUserId(),

                        "Money Recive Sucessfully using Bank Transfer \nAmount:- ₹"

                                + amount);


                return "Money send Sucessfully Sucessfully";

            }

        }


        return "Invalid Credentials";

    }


    /**

     * =========================================================================

     * Send Money By UPI ID

     * =========================================================================

     *

     * Performs a money transfer using

     * receiver UPI ID.

     *

     * Validation Includes:

     * - User Validation

     * - UPI Verification

     * - Transaction PIN Validation

     * - Balance Verification

     * - Self Transfer Validation

     *

     * Transaction Outcome:

     * - Updates balances

     * - Creates transaction record

     * - Sends notifications

     *

     * @param email Customer email

     * @param upiId Receiver UPI ID

     * @param amount Transfer amount

     * @param pin Transaction PIN

     * @return Transaction status message

     */

    @Override

    public String sendMoneyByupiId(

            String email,

            String upiId,

            double amount,

            long pin) {


        Optional<UserEntity> optionalUser =

                userRepository.findByUserEmail(email);


        UserEntity user = optionalUser.orElse(null);


        if (user == null) {

            return "Entered email doesn't exist";

        }


        Optional<BankAccountEntity> optionalSendersBankData =

                bankAccountRepository.findByUserId(

                        user.getUserId());


        BankAccountEntity sendersBankData =

                optionalSendersBankData.orElse(null);


        Optional<BankAccountEntity> optionalReciversBankData =

                bankAccountRepository.findByUpiId(

                        upiId);


        BankAccountEntity reciversBankData =

                optionalReciversBankData.orElse(null);


        TransactionEntity transaction =

                new TransactionEntity();


        if (sendersBankData == null) {

            return "User Didn't have Account";

        }


        if (sendersBankData.getPin() != pin) {

            return "Entered Pin is Invalid";

        }


        if (reciversBankData != null) {


            if (sendersBankData.getAccountNumber()

                    == reciversBankData.getAccountNumber()) {


                return "Self Transfer Not Available";

            }


            transaction.setSendersAccountNumber(

                    sendersBankData.getAccountNumber());


            transaction.setReciversAccountNumber(

                    reciversBankData.getAccountNumber());


            transaction.setSendersName(

                    sendersBankData.getUserName());


            transaction.setReciversName(

                    reciversBankData.getUserName());


            transaction.setPaymentMethod(

                    "UPI PAYMENT");


            transaction.setTransactionType(

                    "TRANSFERED");


            transaction.setAmount(amount);


            transaction.setSenderUpiId(

                    sendersBankData.getUpiId());


            transaction.setReciversUpiId(

                    reciversBankData.getUpiId());


            if (amount > sendersBankData.getBalance()) {


                transaction.setStatus("FAILED");

                transaction.setRemarks("Insufficent Balance");


                saveTransaction(transaction);


                notificationService.saveNotification(

                        user.getUserId(),

                        "Money Sent fail due to Insufficent Balance");


                notificationService.saveNotification(

                        reciversBankData.getUserId(),

                        "Money Recive fail due to Insufficent Balance");


                return "Insufficent Balance";

            } else {


                sendersBankData.setBalance(

                        sendersBankData.getBalance() - amount);


                reciversBankData.setBalance(

                        reciversBankData.getBalance() + amount);


                bankAccountRepository.save(

                        sendersBankData);


                bankAccountRepository.save(

                        reciversBankData);


                transaction.setStatus("SUCESS");


                transaction.setRemarks(

                        "PAYMENT TRANSFERED SUCESSFULLY");


                saveTransaction(transaction);


                notificationService.saveNotification(

                        user.getUserId(),

                        "Money sent Sucessfully using UPI PAYMENT \nAmount:- ₹"

                                + amount);


                notificationService.saveNotification(

                        reciversBankData.getUserId(),

                        "Money Recive Sucessfully using UPI PAYMENT \nAmount:- ₹"

                                + amount);


                return "Money send Sucessfully";

            }

        }


        return "Invalid Credentials";

    }


    /**

     * =========================================================================

     * Get User Transactions

     * =========================================================================

     *

     * Retrieves paginated transaction history

     * for a specific customer account.

     *

     * Transactions are returned in descending

     * order based on transaction time.

     *

     * Debit and credit indicators are calculated

     * dynamically for display purposes.

     *

     * @param accountNumber Customer account number

     * @param page Page number

     * @param size Records per page

     * @return Paginated Transaction DTO list

     */

    @Override

    public Page<TransactionDTO> getUserTransactions(

            Long accountNumber,

            int page,

            int size) {


        Page<TransactionEntity> transactions =

                transactionRepository

                        .findBySendersAccountNumberOrReciversAccountNumberOrderByPaymentTimeDesc(

                                accountNumber,

                                accountNumber,

                                PageRequest.of(page, size));


        return transactions.map(txn -> {


            TransactionDTO dto =

                    new TransactionDTO();


            dto.setTransactionId(

                    txn.getTransactionId());


            dto.setAmount(

                    txn.getAmount());


            dto.setStatus(

                    txn.getStatus());


            dto.setRemarks(

                    txn.getRemarks());


            dto.setPaymentMethod(

                    txn.getPaymentMethod());


            dto.setPaymentTime(

                    txn.getPaymentTime());


            dto.setSenderName(

                    txn.getSendersName());


            dto.setReceiverName(

                    txn.getReciversName());


            dto.setSenderAccountNumber(

                    txn.getSendersAccountNumber());


            dto.setReceiverAccountNumber(

                    txn.getReciversAccountNumber());


            dto.setSenderUpiId(

                    txn.getSenderUpiId());


            dto.setReceiverUpiId(

                    txn.getReciversUpiId());


            if (accountNumber.equals(

                    txn.getSendersAccountNumber())) {


                dto.setTransactionType("DEBIT");


            } else {


                dto.setTransactionType("CREDIT");

            }


            return dto;

        });

    }


    /**

     * =========================================================================

     * Get All Transactions For Admin

     * =========================================================================

     *

     * Retrieves paginated transaction records

     * across the entire EZPAY application.

     *

     * Intended for:

     * - Admin Dashboard

     * - Audit Reports

     * - Transaction Monitoring

     * - Compliance Activities

     *

     * Transactions are sorted in descending

     * order by payment time.

     *

     * @param page Page number

     * @param size Records per page

     * @return Paginated Admin Transaction DTO list

     */

    @Override

    public Page<AdminTransactionDTO> getAllTransactions(

            int page,

            int size) {


        Page<TransactionEntity> transactions =

                transactionRepository

                        .findAllByOrderByPaymentTimeDesc(

                                PageRequest.of(page, size));


        return transactions.map(txn -> {


            AdminTransactionDTO dto =

                    new AdminTransactionDTO();


            dto.setTransactionId(

                    txn.getTransactionId());


            dto.setSenderName(

                    txn.getSendersName());


            dto.setReceiverName(

                    txn.getReciversName());


            dto.setSenderUpiId(

                    txn.getSenderUpiId());


            dto.setReceiverUpiId(

                    txn.getReciversUpiId());


            dto.setSenderAccountNumber(

                    txn.getSendersAccountNumber());


            dto.setReceiverAccountNumber(

                    txn.getReciversAccountNumber());


            dto.setAmount(

                    txn.getAmount());


            dto.setPaymentMethod(

                    txn.getPaymentMethod());


            dto.setStatus(

                    txn.getStatus());


            dto.setRemarks(

                    txn.getRemarks());


            dto.setPaymentTime(

                    txn.getPaymentTime());


            return dto;

        });

    }

}
 