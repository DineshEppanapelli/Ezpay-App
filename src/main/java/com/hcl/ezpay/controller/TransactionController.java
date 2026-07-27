package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;

import org.springframework.web.bind.annotation.*;


import com.hcl.ezpay.dto.AdminTransactionDTO;

import com.hcl.ezpay.dto.TransactionDTO;

import com.hcl.ezpay.entity.TransactionEntity;

import com.hcl.ezpay.service.TransactionService;


/**

* ============================================================================

* Transaction Controller

* ============================================================================

*

* This controller handles all transaction-related

* operations within the EZPAY application.

*

* Features:

* - Save Transaction

* - View All Transactions

* - View Transactions By Account Number

* - Send Money Using Bank Transfer

* - Send Money Using UPI

* - Transaction History With Pagination

* - Admin Transaction Management

*

* This controller acts as the API layer between

* frontend requests and transaction business logic.

*

* ============================================================================

*/

@RestController

@RequestMapping("/transaction")

@CrossOrigin(origins = "http://localhost:4200")

public class TransactionController {


    /**

     * Service dependency responsible for

     * handling transaction-related business operations.

     */

    @Autowired

    private TransactionService transactionService;


    /**

     * =========================================================================

     * Save Transaction

     * =========================================================================

     *

     * Saves a transaction record into the system.

     *

     * Transaction details may include:

     * - Sender Information

     * - Receiver Information

     * - Amount

     * - Payment Method

     * - Transaction Status

     * - Transaction Date

     *

     * @param transaction Transaction details

     * @return Status message

     */

    @PostMapping("/save")

    public String saveTransaction(

            @RequestBody TransactionEntity transaction) {


        return transactionService.saveTransaction(transaction);


    }


    /**

     * =========================================================================

     * Get All Transactions

     * =========================================================================

     *

     * Retrieves all transaction records available

     * in the system.

     *

     * Mainly used for transaction reporting

     * and administration purposes.

     *

     * @return List of transactions

     */

    @GetMapping("/getAll")

    public List<TransactionEntity> getAllTransactions() {


        return transactionService.getAllTransactions();


    }


    /**

     * =========================================================================

     * Get Transactions By Account Number

     * =========================================================================

     *

     * Retrieves all transactions linked

     * to a specific account number.

     *

     * @param accountNumber Bank Account Number

     * @return List of transactions

     */

    @GetMapping("/getByAccountNumber/{accountNumber}")

    public List<TransactionEntity> getTransactionsByAccountNumber(

            @PathVariable Long accountNumber) {


        return transactionService

                .getTransactionsByAccountNumber(accountNumber);


    }


    /**

     * =========================================================================

     * Send Money By Bank Transfer

     * =========================================================================

     *

     * Transfers money from the logged-in user's account

     * to another bank account using account number

     * and IFSC code verification.

     *

     * Validation Includes:

     * - User Verification

     * - Receiver Account Verification

     * - IFSC Verification

     * - UPI PIN Verification

     * - Balance Verification

     *

     * @param email Sender Email Address

     * @param accountNum Receiver Account Number

     * @param ifscCode Receiver IFSC Code

     * @param amount Transfer Amount

     * @param pin UPI PIN

     * @return Transaction Status Message

     */

    @PostMapping("/sendMoneyByBankTransfer")

    public String sendMoneyByBankTransfer(

            @RequestParam String email,

            @RequestParam Long accountNum,

            @RequestParam String ifscCode,

            @RequestParam double amount,

            @RequestParam long pin) {


        return transactionService.sendMoneyByBankTransfer(

                email,

                accountNum,

                ifscCode,

                amount,

                pin);


    }


    /**

     * =========================================================================

     * Send Money By UPI

     * =========================================================================

     *

     * Transfers money using the receiver's UPI ID.

     *

     * Validation Includes:

     * - Sender Verification

     * - Receiver Verification

     * - UPI Verification

     * - UPI PIN Verification

     * - Balance Verification

     *

     * @param email Sender Email Address

     * @param upiId Receiver UPI ID

     * @param amount Transfer Amount

     * @param pin UPI PIN

     * @return Transaction Status Message

     */

    @PostMapping("/sendMoneyByUpi")

    public String sendMoneyByUpi(

            @RequestParam String email,

            @RequestParam String upiId,

            @RequestParam double amount,

            @RequestParam long pin) {


        return transactionService.sendMoneyByupiId(

                email,

                upiId,

                amount,

                pin);


    }


    /**

     * =========================================================================

     * Get User Transaction History

     * =========================================================================

     *

     * Retrieves paginated transaction history

     * for a specific account.

     *

     * Used by:

     * - Transaction History Page

     * - User Dashboard

     * - Statement Generation

     *

     * @param accountNumber User Account Number

     * @param page Page Number

     * @param size Records Per Page

     * @return Paginated transaction history

     */

    @GetMapping("/history/{accountNumber}")

    public Page<TransactionDTO> getUserTransactions(


            @PathVariable Long accountNumber,


            @RequestParam(defaultValue = "0") int page,


            @RequestParam(defaultValue = "10") int size) {


        return transactionService.getUserTransactions(

                accountNumber,

                page,

                size);


    }


    /**

     * =========================================================================

     * Get All Transactions For Admin

     * =========================================================================

     *

     * Retrieves paginated transaction records

     * for administrative monitoring and reporting.

     *

     * Admin Information Includes:

     * - Transaction ID

     * - User Details

     * - Payment Type

     * - Amount

     * - Transaction Status

     * - Transaction Date

     *

     * @param page Page Number

     * @param size Records Per Page

     * @return Paginated admin transaction data

     */

    @GetMapping("/admin/transactions")

    public Page<AdminTransactionDTO> getAllTransactions(


            @RequestParam int page,


            @RequestParam int size) {


        return transactionService.getAllTransactions(

                page,

                size);


    }


}
 