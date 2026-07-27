package com.hcl.ezpay.controller;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;


import com.hcl.ezpay.dto.UserHeaderDto;

import com.hcl.ezpay.service.BankAccountServiceImpl;


/**

* ============================================================================

* Bank Account Controller

* ============================================================================

*

* This controller handles all bank account related operations

* within the EZPAY application.

*

* Features:

* - Create Bank Account

* - Update UPI PIN

* - Update UPI ID

* - Add Balance

* - Fetch User Header Information

*

* This controller acts as the API layer between

* frontend requests and bank account business logic.

*

* ============================================================================

*/

@RestController

@RequestMapping("/bank")

@CrossOrigin(origins = "http://localhost:4200")

public class BankAccountController {


    /**

     * Service dependency responsible for

     * handling all bank account related

     * business operations.

     */

    @Autowired

    private BankAccountServiceImpl bankAccountService;


    /**

     * =========================================================================

     * Create Bank Account

     * =========================================================================

     *

     * Creates a new bank account for the user.

     *

     * Account Information Includes:

     * - User Name

     * - Aadhaar Number

     * - PAN Number

     * - UPI ID

     * - UPI PIN

     * - Profile Image

     *

     * @param email User Email Address

     * @param userName User Name

     * @param adharNumber Aadhaar Number

     * @param panNumber PAN Number

     * @param upiId UPI ID

     * @param pin UPI PIN

     * @param file User Profile Image

     * @return Account Creation Status Message

     */

    @PostMapping("/createAccount")

    public ResponseEntity<String> createBankAccount(


            @RequestParam String email,

            @RequestParam String userName,

            @RequestParam String adharNumber,

            @RequestParam String panNumber,

            @RequestParam String upiId,

            @RequestParam Long pin,

            @RequestParam("file") MultipartFile file) {


        String response = bankAccountService.createBankAccount(

                email,

                userName,

                adharNumber,

                panNumber,

                upiId,

                pin,

                file);


        return ResponseEntity.ok(response);

    }


    /**

     * =========================================================================

     * Update UPI PIN

     * =========================================================================

     *

     * Updates the user's UPI PIN.

     *

     * @param email User Email Address

     * @param pin New UPI PIN

     * @return Update Status Message

     */

    @PostMapping("/setPin")

    public String setPin(

            @RequestParam String email,

            @RequestParam long pin) {


        return bankAccountService.updatePin(email, pin);

    }


    /**

     * =========================================================================

     * Update UPI ID

     * =========================================================================

     *

     * Updates the user's registered UPI ID.

     *

     * @param email User Email Address

     * @param upiId New UPI ID

     * @return Update Status Message

     */

    @PostMapping("/updateUpiId")

    public String updateUpiId(

            @RequestParam String email,

            @RequestParam String upiId) {


        return bankAccountService.updateUpiId(email, upiId);

    }


    /**

     * =========================================================================

     * Add Balance

     * =========================================================================

     *

     * Adds money to the user's bank account.

     *

     * @param email User Email Address

     * @param amount Amount To Be Added

     * @return Status Message

     */

    @PostMapping("/addBalance")

    public String addBalance(

            @RequestParam String email,

            @RequestParam double amount) {


        return bankAccountService.addBalance(email, amount);

    }


    /**

     * =========================================================================

     * Get User Header Information

     * =========================================================================

     *

     * Retrieves user header details required

     * for dashboard and profile sections.

     *

     * Information Includes:

     * - User Name

     * - User ID

     * - Profile Image

     *

     * @param email User Email Address

     * @return UserHeaderDto containing user header details

     */

    @GetMapping("/user-header")

    public ResponseEntity<UserHeaderDto> getUserHeader(

            @RequestParam String email) {


        return ResponseEntity.ok(

                bankAccountService.getUserHeader(email));

    }


}
 