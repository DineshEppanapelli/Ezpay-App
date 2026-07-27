package com.hcl.ezpay.service;


import java.time.LocalDateTime;

import java.util.List;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.entity.BankAccountEntity;

import com.hcl.ezpay.entity.BillEntity;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.repository.BankAccountRepository;

import com.hcl.ezpay.repository.BillRepository;


import jakarta.transaction.Transactional;


/**

* ============================================================================

* Bill Service Implementation

* ============================================================================

*

* This service implementation contains all business logic

* related to bill management within the EZPAY application.

*

* Features:

* - Add New Bills

* - Retrieve User Bills

* - Pay Bills

* - Update Existing Bills

* - Generate Payment Transactions

* - Send Payment Notifications

*

* This class acts as the bridge between

* the Controller Layer and Repository Layer.

*

* ============================================================================

*/

@Service

@Transactional

public class BillServiceImpl implements BillService {


    /**

     * Repository dependency responsible for

     * bill-related database operations.

     */

    @Autowired

    private BillRepository billRepository;


    /**

     * Service dependency responsible for

     * notification management operations.

     */

    @Autowired

    private NotificationServiceImpl notificationService;


    /**

     * Service dependency responsible for

     * transaction-related operations.

     */

    @Autowired

    private TransactionServiceImpl transactionService;


    /**

     * Repository dependency responsible for

     * bank account-related database operations.

     */

    @Autowired

    private BankAccountRepository bankAccountRepository;


    /**

     * =========================================================================

     * Add Bill

     * =========================================================================

     *

     * Creates a new bill for the user.

     *

     * During bill creation:

     * - Bill status is set to PENDING

     * - Creation timestamp is generated

     * - Bill details are stored in database

     *

     * @param bill Bill details

     * @return Status message

     */

    @Override

    public String addBill(BillEntity bill) {


        bill.setStatus("PENDING");


        bill.setCreatedDate(LocalDateTime.now());


        billRepository.save(bill);


        return "Bill Added Successfully";

    }


    /**

     * =========================================================================

     * Get Bills

     * =========================================================================

     *

     * Retrieves all bills associated with

     * a specific user.

     *

     * Commonly used for:

     * - Bill Dashboard

     * - Bill Management Page

     * - Payment Tracking

     * - Upcoming Bills

     *

     * @param userId Unique User Identifier

     * @return List of user bills

     */

    @Override

    public List<BillEntity> getBills(String userId) {


        return billRepository.findByUserId(userId);

    }


    /**

     * =========================================================================

     * Pay Bill

     * =========================================================================

     *

     * Processes payment for a specific bill.

     *

     * Validation Includes:

     * - Bill Verification

     * - Account Verification

     * - UPI PIN Verification

     * - Balance Verification

     *

     * After Successful Payment:

     * - Balance is deducted

     * - Bill status becomes PAID

     * - Transaction is recorded

     * - Notification is generated

     *

     * If payment fails:

     * - Failed transaction is recorded

     * - Failure notification is generated

     *

     * @param billId Unique Bill Identifier

     * @param pin User UPI PIN

     * @return Payment status message

     */

    @Override

    public String payBill(Long billId, long pin) {


        BillEntity bill =

                billRepository.findById(billId)

                        .orElseThrow(() ->

                                new RuntimeException("Bill Not Found"));


        if ("PAID".equals(bill.getStatus())) {


            return "Bill Already Paid";

        }


        Optional<BankAccountEntity> optionalSendersBankData =

                bankAccountRepository.findByUserId(

                        bill.getUserId());


        BankAccountEntity senderAccount =

                optionalSendersBankData.orElse(null);


        if (senderAccount == null) {


            return "Account Not Found";

        }


        /**

         * Validate UPI PIN.

         */

        if (senderAccount.getPin() != pin) {


            return "Invalid Pin";

        }


        /**

         * Create transaction record.

         */

        TransactionEntity transaction =

                new TransactionEntity();


        transaction.setSendersAccountNumber(

                senderAccount.getAccountNumber());


        transaction.setReciversAccountNumber(null);


        transaction.setSendersName(

                senderAccount.getUserName());


        transaction.setReciversName(

                bill.getCategory());


        transaction.setPaymentMethod(

                "UPI PAYMENT");


        transaction.setTransactionType(

                "TRANSFERED");


        transaction.setAmount(

                bill.getAmount());


        transaction.setSenderUpiId(

                senderAccount.getUpiId());


        transaction.setReciversUpiId(null);


        /**

         * Check balance before payment.

         */

        if (senderAccount.getBalance() < bill.getAmount()) {


            transaction.setStatus("FAILED");


            transaction.setRemarks(

                    "Insufficent Balance");


            transactionService.saveTransaction(transaction);


            notificationService.saveNotification(

                    bill.getUserId(),

                    "Money Sent fail due to Insufficent Balance");


            return "Insufficient Balance";

        }


        /**

         * Deduct amount from account balance.

         */

        senderAccount.setBalance(

                senderAccount.getBalance()

                        - bill.getAmount());


        bankAccountRepository.save(senderAccount);


        /**

         * Mark bill as paid.

         */

        bill.setStatus("PAID");


        billRepository.save(bill);


        /**

         * Save successful transaction.

         */

        transaction.setStatus("SUCESS");


        transaction.setRemarks(

                "PAYMENT TRANSFERED SUCESSFULLY");


        transactionService.saveTransaction(transaction);


        /**

         * Generate success notification.

         */

        notificationService.saveNotification(

                bill.getUserId(),

                "Money sent Sucessfully for "

                        + bill.getCategory()

                        + " \nAmount:- ₹"

                        + bill.getAmount());


        return "Bill Paid Successfully";

    }


    /**

     * =========================================================================

     * Update Bill

     * =========================================================================

     *

     * Updates an existing bill's information.

     *

     * Updated Information May Include:

     * - Bill Name

     * - Category

     * - Amount

     * - Due Date

     * - Status

     *

     * @param bill Updated bill details

     * @return Status message

     */

    @Override

    public String updateBill(BillEntity bill) {


        billRepository.save(bill);


        return "Bill Updated Successfully";

    }


}
 