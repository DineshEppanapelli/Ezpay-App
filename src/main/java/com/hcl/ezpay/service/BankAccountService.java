package com.hcl.ezpay.service;


import org.springframework.web.multipart.MultipartFile;


import com.hcl.ezpay.dto.UserHeaderDto;


/**

* ============================================================================

* Bank Account Service

* ============================================================================

*

* This service interface defines all bank account-related

* business operations within the EZPAY application.

*

* Features:

* - Bank Account Creation

* - UPI PIN Management

* - UPI ID Management

* - Account Balance Management

* - User Header Information Management

*

* The implementation of this interface handles

* all business logic related to banking operations.

*

* ============================================================================

*/

public interface BankAccountService {


    /**

     * =========================================================================

     * Create Bank Account

     * =========================================================================

     *

     * Creates a new bank account for the user.

     *

     * Account Information Includes:

     * - User Details

     * - Aadhaar Number

     * - PAN Number

     * - UPI Information

     * - UPI PIN

     * - Profile Picture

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

    String createBankAccount(

            String email,

            String userName,

            String adharNumber,

            String panNumber,

            String upiId,

            Long pin,

            MultipartFile file);


    /**

     * =========================================================================

     * Update UPI PIN

     * =========================================================================

     *

     * Updates the user's UPI PIN.

     *

     * @param email User Email Address

     * @param pin New UPI PIN

     * @return Update status message

     */

    String updatePin(

            String email,

            long pin);


    /**

     * =========================================================================

     * Update UPI ID

     * =========================================================================

     *

     * Updates the user's registered UPI ID.

     *

     * @param email User Email Address

     * @param upiId New UPI ID

     * @return Update status message

     */

    String updateUpiId(

            String email,

            String upiId);


    /**

     * =========================================================================

     * Add Balance

     * =========================================================================

     *

     * Credits money into the user's bank account.

     *

     * @param email User Email Address

     * @param amount Amount To Be Added

     * @return Status message

     */

    String addBalance(

            String email,

            double amount);


    /**

     * =========================================================================

     * Get User Header Information

     * =========================================================================

     *

     * Retrieves user header details required

     * for dashboard and profile sections.

     *

     * Header Information Includes:

     * - User ID

     * - User Name

     * - Profile Image

     *

     * @param email User Email Address

     * @return UserHeaderDto containing user header information

     */

    UserHeaderDto getUserHeader(

            String email);


}
 