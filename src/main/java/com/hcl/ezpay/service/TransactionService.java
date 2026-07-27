package com.hcl.ezpay.service;


import java.util.List;


import org.springframework.data.domain.Page;


import com.hcl.ezpay.dto.AdminTransactionDTO;

import com.hcl.ezpay.dto.TransactionDTO;

import com.hcl.ezpay.entity.TransactionEntity;


/**

* ============================================================================

* Transaction Service

* ============================================================================

*

* This service interface defines all transaction-related

* business operations within the EZPAY Digital Banking Application.

*

* Features:

* - Save Transaction Details

* - Retrieve Customer Transactions

* - Retrieve All Transactions For Admin

* - Bank Account Fund Transfers

* - UPI Based Fund Transfers

* - Transaction History Management

* - Pagination Support

*

* The implementation of this interface handles

* secure money transfer operations and transaction

* management across the banking platform.

*

* Supported Transaction Types:

* - Bank Account Transfers

* - UPI Transfers

* - Wallet Transactions

* - Fund Transfers Between Customers

* - Administrative Transaction Monitoring

*

* ============================================================================

*/

public interface TransactionService {


    /**

     * =========================================================================

     * Save Transaction

     * =========================================================================

     *

     * Saves a new transaction record into the system.

     *

     * This method is typically invoked after a transaction

     * has been successfully processed and validated.

     *

     * @param transaction Transaction Entity containing

     *                    transaction information

     * @return Success or Failure Message

     */

    String saveTransaction(TransactionEntity transaction);


    /**

     * =========================================================================

     * Get All Transactions

     * =========================================================================

     *

     * Retrieves all transaction records stored

     * within the application.

     *

     * Primarily used for:

     * - Administrative Monitoring

     * - Auditing

     * - Reporting

     *

     * @return List of all transaction records

     */

    List<TransactionEntity> getAllTransactions();


    /**

     * =========================================================================

     * Get Transactions By Account Number

     * =========================================================================

     *

     * Retrieves all transaction records associated

     * with a specific bank account.

     *

     * This includes:

     * - Credit Transactions

     * - Debit Transactions

     * - Transfer Activities

     *

     * @param accountNumber Customer Account Number

     * @return List of matching transactions

     */

    List<TransactionEntity> getTransactionsByAccountNumber(

            Long accountNumber);


    /**

     * =========================================================================

     * Send Money By Bank Transfer

     * =========================================================================

     *

     * Processes a fund transfer using

     * beneficiary bank account details.

     *

     * Validation includes:

     * - Customer Authentication

     * - PIN Verification

     * - Account Validation

     * - Balance Verification

     * - IFSC Verification

     *

     * @param email Customer Registered Email Address

     * @param accountNum Beneficiary Account Number

     * @param ifscCode Beneficiary IFSC Code

     * @param amount Transfer Amount

     * @param pin Customer Transaction PIN

     * @return Transaction Processing Status Message

     */

    String sendMoneyByBankTransfer(

            String email,

            long accountNum,

            String ifscCode,

            double amount,

            long pin);


    /**

     * =========================================================================

     * Send Money By UPI ID

     * =========================================================================

     *

     * Processes a secure fund transfer

     * using a beneficiary UPI ID.

     *

     * Validation includes:

     * - UPI Verification

     * - Customer Authentication

     * - PIN Validation

     * - Balance Verification

     *

     * @param email Customer Registered Email Address

     * @param upiId Beneficiary UPI ID

     * @param amount Transfer Amount

     * @param pin Customer Transaction PIN

     * @return Transaction Processing Status Message

     */

    String sendMoneyByupiId(

            String email,

            String upiId,

            double amount,

            long pin);


    /**

     * =========================================================================

     * Get User Transactions

     * =========================================================================

     *

     * Retrieves paginated transaction history

     * for a specific customer account.

     *

     * Useful for:

     * - Mini Statements

     * - Transaction History Screens

     * - Customer Dashboards

     *

     * @param accountNumber Customer Account Number

     * @param page Requested Page Number

     * @param size Records Per Page

     * @return Paginated Transaction DTO List

     */

    Page<TransactionDTO> getUserTransactions(

            Long accountNumber,

            int page,

            int size);


    /**

     * =========================================================================

     * Get All Transactions For Admin

     * =========================================================================

     *

     * Retrieves paginated transaction records

     * across the entire banking platform.

     *

     * Intended for:

     * - Admin Dashboard

     * - Transaction Monitoring

     * - Compliance Reporting

     * - Fraud Detection Activities

     *

     * @param page Requested Page Number

     * @param size Records Per Page

     * @return Paginated Admin Transaction DTO List

     */

    Page<AdminTransactionDTO> getAllTransactions(

            int page,

            int size);

}
 