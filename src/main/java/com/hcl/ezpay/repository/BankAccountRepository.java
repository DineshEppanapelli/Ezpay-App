package com.hcl.ezpay.repository;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;


import com.hcl.ezpay.entity.BankAccountEntity;


/**

* ============================================================================

* Bank Account Repository

* ============================================================================

*

* Repository interface responsible for handling

* database operations related to BankAccountEntity.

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

* for account-specific business requirements.

*

* ============================================================================

*/

public interface BankAccountRepository

        extends JpaRepository<BankAccountEntity, Long> {


    /**

     * =========================================================================

     * Generate Next Account Number

     * =========================================================================

     *

     * Retrieves the next value from ACCOUNT_SEQ.

     *

     * This value is used for generating unique

     * bank account numbers during account creation.

     *

     * @return Next sequence value

     */

    @Query(

            value = "SELECT ACCOUNT_SEQ.NEXTVAL FROM DUAL",

            nativeQuery = true)

    Long getNextAccountNumber();


    /**

     * =========================================================================

     * Find Account By User ID

     * =========================================================================

     *

     * Retrieves bank account details associated

     * with a specific user.

     *

     * @param userId Unique User Identifier

     * @return Optional containing BankAccountEntity

     */

    Optional<BankAccountEntity> findByUserId(String userId);


    /**

     * =========================================================================

     * Find Account By Account Number And IFSC Code

     * =========================================================================

     *

     * Retrieves bank account details using

     * account number and IFSC code.

     *

     * Commonly used for:

     * - Bank Transfers

     * - Account Validation

     * - Receiver Verification

     *

     * @param accountNumber Bank Account Number

     * @param ifscCode IFSC Code

     * @return Optional containing BankAccountEntity

     */

    Optional<BankAccountEntity> findByAccountNumberAndIfscCode(

            long accountNumber,

            String ifscCode);


    /**

     * =========================================================================

     * Find Account By UPI ID

     * =========================================================================

     *

     * Retrieves account information using

     * the registered UPI ID.

     *

     * Commonly used for:

     * - UPI Payments

     * - UPI Validation

     * - Receiver Verification

     *

     * @param upiId Registered UPI ID

     * @return Optional containing BankAccountEntity

     */

    Optional<BankAccountEntity> findByUpiId(String upiId);


}
 