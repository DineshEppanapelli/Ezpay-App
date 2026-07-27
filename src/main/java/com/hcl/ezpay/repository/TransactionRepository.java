package com.hcl.ezpay.repository;


import java.util.List;


import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;


import com.hcl.ezpay.entity.TransactionEntity;


/**

* ============================================================================

* Transaction Repository

* ============================================================================

*

* Repository interface responsible for performing

* database operations related to TransactionEntity.

*

* By extending JpaRepository, this repository provides:

* - Save Operations

* - Update Operations

* - Delete Operations

* - Find By ID Operations

* - Find All Operations

* - Pagination Support

* - Sorting Support

*

* Additional custom query methods are provided

* for transaction-specific business requirements.

*

* ============================================================================

*/

public interface TransactionRepository

        extends JpaRepository<TransactionEntity, String> {


    /**

     * =========================================================================

     * Find Transactions By Sender Account Number

     * =========================================================================

     *

     * Retrieves all transactions where the given

     * account acted as the sender.

     *

     * Commonly used for:

     * - Sent Money History

     * - Debit Transactions

     *

     * @param accountNumber Sender Account Number

     * @return List of transactions

     */

    List<TransactionEntity> findBySendersAccountNumber(

            Long accountNumber);


    /**

     * =========================================================================

     * Find Transactions By Receiver Account Number

     * =========================================================================

     *

     * Retrieves all transactions where the given

     * account acted as the receiver.

     *

     * Commonly used for:

     * - Received Money History

     * - Credit Transactions

     *

     * @param accountNumber Receiver Account Number

     * @return List of transactions

     */

    List<TransactionEntity> findByReciversAccountNumber(

            Long accountNumber);


    /**

     * =========================================================================

     * Find Transactions By Sender Or Receiver Account Number

     * =========================================================================

     *

     * Retrieves all transactions related to

     * a specific account regardless of whether

     * the account was sender or receiver.

     *

     * Commonly used for:

     * - Transaction History

     * - Account Statements

     * - Dashboard Statistics

     *

     * @param senderAccNo Sender Account Number

     * @param receiverAccNo Receiver Account Number

     * @return List of transactions

     */

    List<TransactionEntity>

    findBySendersAccountNumberOrReciversAccountNumber(

            Long senderAccNo,

            Long receiverAccNo);


    /**

     * =========================================================================

     * Get Paginated Transaction History

     * =========================================================================

     *

     * Retrieves paginated transaction records

     * associated with a user account.

     *

     * Results are sorted by payment time

     * in descending order.

     *

     * Latest transactions appear first.

     *

     * Commonly used for:

     * - Transaction History Page

     * - User Dashboard

     * - Account Statement Generation

     *

     * @param senderAccount Sender Account Number

     * @param receiverAccount Receiver Account Number

     * @param pageable Pagination Information

     * @return Paginated transaction history

     */

    Page<TransactionEntity>

    findBySendersAccountNumberOrReciversAccountNumberOrderByPaymentTimeDesc(

            Long senderAccount,

            Long receiverAccount,

            Pageable pageable);


    /**

     * =========================================================================

     * Get All Transactions For Admin

     * =========================================================================

     *

     * Retrieves all transaction records

     * in paginated format.

     *

     * Results are sorted by payment time

     * in descending order.

     *

     * Latest transactions appear first.

     *

     * Commonly used for:

     * - Admin Transaction Management

     * - Transaction Monitoring

     * - Reporting

     * - Auditing

     *

     * @param pageable Pagination Information

     * @return Paginated transaction records

     */

    Page<TransactionEntity>

    findAllByOrderByPaymentTimeDesc(

            Pageable pageable);


}
 