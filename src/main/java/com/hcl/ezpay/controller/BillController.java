package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;


import com.hcl.ezpay.entity.BillEntity;

import com.hcl.ezpay.service.BillService;


/**

* ============================================================================

* Bill Controller

* ============================================================================

*

* This controller handles all bill management operations

* within the EZPAY application.

*

* Features:

* - Add New Bills

* - View User Bills

* - Pay Bills

* - Update Existing Bills

*

* The controller acts as an API layer between

* frontend requests and bill service business logic.

*

* ============================================================================

*/

@RestController

@RequestMapping("/bill")

@CrossOrigin("*")

public class BillController {


    /**

     * Service dependency responsible for

     * handling bill-related business operations.

     */

    @Autowired

    private BillService billService;


    /**

     * =========================================================================

     * Add Bill

     * =========================================================================

     *

     * Creates a new bill for the user.

     *

     * Bill Information May Include:

     * - Bill Name

     * - Bill Amount

     * - Due Date

     * - Reminder Date

     * - User Information

     *

     * @param bill Bill details received from frontend

     * @return Status message indicating success or failure

     */

    @PostMapping("/add")

    public String addBill(

            @RequestBody BillEntity bill) {


        return billService.addBill(bill);

    }


    /**

     * =========================================================================

     * Get User Bills

     * =========================================================================

     *

     * Retrieves all bills associated with

     * the specified user.

     *

     * Used by:

     * - User Dashboard

     * - Bill Management Page

     * - Reminder Services

     *

     * @param userId Unique User ID

     * @return List of bills belonging to the user

     */

    @GetMapping("/user/{userId}")

    public List<BillEntity> getBills(

            @PathVariable String userId) {


        return billService.getBills(userId);

    }


    /**

     * =========================================================================

     * Pay Bill

     * =========================================================================

     *

     * Processes bill payment using the

     * user's UPI PIN.

     *

     * Validation Includes:

     * - Bill Existence Verification

     * - UPI PIN Verification

     * - Sufficient Balance Verification

     *

     * After successful payment:

     * - Bill status is updated

     * - Account balance is deducted

     * - Transaction details are recorded

     *

     * @param billId Unique Bill Identifier

     * @param pin User UPI PIN

     * @return Payment status message

     */

    @PutMapping("/pay/{billId}/{pin}")

    public String payBill(

            @PathVariable Long billId,

            @PathVariable Integer pin) {


        return billService.payBill(

                billId,

                pin

        );

    }


    /**

     * =========================================================================

     * Update Bill

     * =========================================================================

     *

     * Updates an existing bill's information.

     *

     * Updated Details May Include:

     * - Amount

     * - Due Date

     * - Reminder Date

     * - Bill Description

     * - Recurring Settings

     *

     * @param bill Updated bill details

     * @return Status message indicating update result

     */

    @PutMapping("/update")

    public String updateBill(

            @RequestBody BillEntity bill) {


        return billService.updateBill(bill);

    }


}
 