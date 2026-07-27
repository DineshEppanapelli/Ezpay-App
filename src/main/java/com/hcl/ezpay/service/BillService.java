package com.hcl.ezpay.service;


import java.util.List;


import com.hcl.ezpay.entity.BillEntity;


/**

* ============================================================================

* Bill Service

* ============================================================================

*

* This service interface defines all bill-related

* business operations within the EZPAY application.

*

* Features:

* - Add New Bills

* - Retrieve User Bills

* - Pay Bills

* - Update Existing Bills

*

* The implementation of this interface handles

* all business logic related to bill management

* and bill payment operations.

*

* ============================================================================

*/

public interface BillService {


    /**

     * =========================================================================

     * Add Bill

     * =========================================================================

     *

     * Creates a new bill for a user.

     *

     * Bill Information May Include:

     * - Bill Name

     * - Category

     * - Amount

     * - Due Date

     * - User Information

     *

     * @param bill Bill details

     * @return Status message

     */

    String addBill(BillEntity bill);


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

     * - Bill Management

     * - Payment Tracking

     * - Upcoming Bill Reminders

     *

     * @param userId Unique User Identifier

     * @return List of user bills

     */

    List<BillEntity> getBills(String userId);


    /**

     * =========================================================================

     * Pay Bill

     * =========================================================================

     *

     * Processes payment for a specific bill.

     *

     * Validation Includes:

     * - Bill Verification

     * - UPI PIN Verification

     * - Available Balance Verification

     *

     * After successful payment:

     * - Bill status becomes PAID

     * - Amount is deducted from account

     * - Transaction is recorded

     *

     * @param billId Unique Bill Identifier

     * @param pin User UPI PIN

     * @return Payment status message

     */

    String payBill(

            Long billId,

            long pin);


    /**

     * =========================================================================

     * Update Bill

     * =========================================================================

     *

     * Updates existing bill details.

     *

     * Updated Information May Include:

     * - Bill Name

     * - Category

     * - Amount

     * - Due Date

     * - Status

     *

     * @param bill Updated bill information

     * @return Update status message

     */

    String updateBill(BillEntity bill);


}
 