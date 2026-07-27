package com.hcl.ezpay.entity;


import jakarta.persistence.*;

import jakarta.persistence.Entity;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.SequenceGenerator;

import jakarta.persistence.Table;


/**

* ============================================================================

* Bank Account Entity

* ============================================================================

*

* This entity represents the bank account details of a user

* within the EZPAY application.

*

* The entity is mapped to the BANKACCOUNT_TAB table and stores:

* - User Information

* - KYC Details

* - Banking Information

* - UPI Information

* - Account Balance

* - Security PIN

* - Profile Picture

*

* Each user can have one associated bank account

* used for payments and transactions.

*

* ============================================================================

*/

@Entity

@Table(name = "BANKACCOUNT_TAB")

public class BankAccountEntity {


    /**

     * Unique Bank Account Record Identifier.

     *

     * Generated using BANK_SEQ sequence.

     */

    @Id

    @GeneratedValue(

            strategy = GenerationType.SEQUENCE,

            generator = "bank_seq_gen")

    @SequenceGenerator(

            name = "bank_seq_gen",

            sequenceName = "BANK_SEQ",

            allocationSize = 1)

    private Long bankId;


    /**

     * Unique User Identifier associated

     * with this bank account.

     */

    @Column(name = "user_id")

    private String userId;


    /**

     * Account Holder Name.

     */

    @Column(name = "user_name")

    private String userName;


    /**

     * Aadhaar Number of account holder.

     */

    @Column(name = "adhar_number")

    private String adharNumber;


    /**

     * PAN Card Number of account holder.

     */

    @Column(name = "pan_number")

    private String panNumber;


    /**

     * User Profile Picture stored as

     * byte array in database.

     */

    @Column(name = "profile_pic")

    private byte[] profilePic;


    /**

     * Unique Bank Account Number.

     */

    @Column(name = "account_number")

    private long accountNumber;


    /**

     * IFSC Code of the bank branch.

     */

    @Column(name = "ifsc_code")

    private String ifscCode;


    /**

     * Branch Name associated

     * with the bank account.

     */

    @Column(name = "branch_name")

    private String branchName;


    /**

     * User UPI Identifier.

     */

    @Column(name = "upi_id")

    private String upiId;


    /**

     * Current available balance

     * in the bank account.

     */

    @Column(name = "balance")

    private double balance;


    /**

     * Secure UPI PIN used for

     * transaction authentication.

     */

    @Column(name = "pin")

    private Long pin;


    /**

     * Default Constructor.

     */

    public BankAccountEntity() {

    }


    /**

     * Parameterized Constructor.

     *

     * @param bankId Bank Record ID

     * @param userId User ID

     * @param userName User Name

     * @param adharNumber Aadhaar Number

     * @param panNumber PAN Number

     * @param profilePic Profile Picture

     * @param accountNumber Account Number

     * @param ifscCode IFSC Code

     * @param branchName Branch Name

     * @param upiId UPI ID

     * @param balance Available Balance

     * @param pin UPI PIN

     */

    public BankAccountEntity(

            Long bankId,

            String userId,

            String userName,

            String adharNumber,

            String panNumber,

            byte[] profilePic,

            long accountNumber,

            String ifscCode,

            String branchName,

            String upiId,

            double balance,

            Long pin) {


        super();

        this.bankId = bankId;

        this.userId = userId;

        this.userName = userName;

        this.adharNumber = adharNumber;

        this.panNumber = panNumber;

        this.profilePic = profilePic;

        this.accountNumber = accountNumber;

        this.ifscCode = ifscCode;

        this.branchName = branchName;

        this.upiId = upiId;

        this.balance = balance;

        this.pin = pin;

    }


    /**

     * Retrieves Bank Record ID.

     *

     * @return Bank Record ID

     */

    public Long getBankId() {

        return bankId;

    }


    /**

     * Sets Bank Record ID.

     *

     * @param bankId Bank Record ID

     */

    public void setBankId(Long bankId) {

        this.bankId = bankId;

    }


    /**

     * Retrieves User ID.

     *

     * @return User Identifier

     */

    public String getUserId() {

        return userId;

    }


    /**

     * Sets User ID.

     *

     * @param userId User Identifier

     */

    public void setUserId(String userId) {

        this.userId = userId;

    }


    /**

     * Retrieves User Name.

     *

     * @return Account Holder Name

     */

    public String getUserName() {

        return userName;

    }


    /**

     * Sets User Name.

     *

     * @param userName Account Holder Name

     */

    public void setUserName(String userName) {

        this.userName = userName;

    }


    /**

     * Retrieves Aadhaar Number.

     *

     * @return Aadhaar Number

     */

    public String getAdharNumber() {

        return adharNumber;

    }


    /**

     * Sets Aadhaar Number.

     *

     * @param adharNumber Aadhaar Number

     */

    public void setAdharNumber(String adharNumber) {

        this.adharNumber = adharNumber;

    }


    /**

     * Retrieves PAN Number.

     *

     * @return PAN Number

     */

    public String getPanNumber() {

        return panNumber;

    }


    /**

     * Sets PAN Number.

     *

     * @param panNumber PAN Number

     */

    public void setPanNumber(String panNumber) {

        this.panNumber = panNumber;

    }


    /**

     * Retrieves Profile Picture.

     *

     * @return Profile Picture as byte array

     */

    public byte[] getProfilePic() {

        return profilePic;

    }


    /**

     * Sets Profile Picture.

     *

     * @param profilePic Profile Picture as byte array

     */

    public void setProfilePic(byte[] profilePic) {

        this.profilePic = profilePic;

    }


    /**

     * Retrieves Account Number.

     *

     * @return Bank Account Number

     */

    public long getAccountNumber() {

        return accountNumber;

    }


    /**

     * Sets Account Number.

     *

     * @param accountNumber Bank Account Number

     */

    public void setAccountNumber(long accountNumber) {

        this.accountNumber = accountNumber;

    }


    /**

     * Retrieves IFSC Code.

     *

     * @return IFSC Code

     */

    public String getIfscCode() {

        return ifscCode;

    }


    /**

     * Sets IFSC Code.

     *

     * @param ifscCode IFSC Code

     */

    public void setIfscCode(String ifscCode) {

        this.ifscCode = ifscCode;

    }


    /**

     * Retrieves Branch Name.

     *

     * @return Branch Name

     */

    public String getBranchName() {

        return branchName;

    }


    /**

     * Sets Branch Name.

     *

     * @param branchName Branch Name

     */

    public void setBranchName(String branchName) {

        this.branchName = branchName;

    }


    /**

     * Retrieves UPI ID.

     *

     * @return UPI Identifier

     */

    public String getUpiId() {

        return upiId;

    }


    /**

     * Sets UPI ID.

     *

     * @param upiId UPI Identifier

     */

    public void setUpiId(String upiId) {

        this.upiId = upiId;

    }


    /**

     * Retrieves Account Balance.

     *

     * @return Available Balance

     */

    public double getBalance() {

        return balance;

    }


    /**

     * Sets Account Balance.

     *

     * @param balance Available Balance

     */

    public void setBalance(double balance) {

        this.balance = balance;

    }


    /**

     * Retrieves UPI PIN.

     *

     * @return UPI PIN

     */

    public Long getPin() {

        return pin;

    }


    /**

     * Sets UPI PIN.

     *

     * @param pin UPI PIN

     */

    public void setPin(Long pin) {

        this.pin = pin;

    }


}
 