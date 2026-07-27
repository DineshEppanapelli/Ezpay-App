package com.hcl.ezpay.entity;


import java.time.LocalDate;


import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.Table;


/**

* ============================================================================

* User Entity

* ============================================================================

*

* This entity represents a registered user within the EZPAY application.

*

* The entity is mapped to the USERS_TAB table and stores

* user-related information required for:

*

* - User Registration

* - User Authentication

* - OTP Verification

* - Profile Management

* - Account Activation

* - Dashboard Operations

*

* User Information Includes:

* - Personal Details

* - Contact Information

* - Login Credentials

* - Role Information

* - Verification Details

* - Account Status

*

* ============================================================================

*/

@Entity

@Table(name = "users_tab")

public class UserEntity {


    /**

     * Unique User Identifier.

     *

     * Primary Key of USERS_TAB table.

     */

    @Id

    @Column(name = "user_id")

    private String userId;


    /**

     * Full Name of the User.

     */

    @Column(name = "user_name")

    private String userName;


    /**

     * User Date of Birth.

     */

    @Column(name = "user_dob")

    private LocalDate userDOB;


    /**

     * User Gender.

     */

    @Column(name = "gender")

    private String gender;


    /**

     * User Email Address.

     *

     * Used for:

     * - Login

     * - Account Verification

     * - OTP Verification

     * - Notifications

     */

    @Column(name = "user_email")

    private String userEmail;


    /**

     * Registered Mobile Number.

     */

    @Column(name = "mobile_num")

    private String mobileNum;


    /**

     * Residential Address of User.

     */

    @Column(name = "address")

    private String address;


    /**

     * Encrypted User Password.

     */

    @Column(name = "user_password")

    private String userPassword;


    /**

     * User Registration Date.

     */

    @Column(name = "registration_date")

    private LocalDate registrationDate;


    /**

     * User Role.

     *

     * Examples:

     * - USER

     * - ADMIN

     */

    @Column(name = "role")

    private String role;


    /**

     * One Time Password (OTP)

     * used for verification processes.

     */

    @Column(name = "otp")

    private String otp;


    /**

     * User Verification Status.

     *

     * true  -> Verified

     * false -> Not Verified

     */

    @Column(name = "verified")

    private boolean verified;


    /**

     * User Account Status.

     *

     * true  -> Active

     * false -> Blocked / Inactive

     */

    @Column(name = "isActive")

    private boolean isActive;


    /**

     * Default Constructor.

     */

    public UserEntity() {

    }


    /**

     * Parameterized Constructor.

     *

     * @param userId User Identifier

     * @param userName User Name

     * @param userDOB Date Of Birth

     * @param gender Gender

     * @param userEmail Email Address

     * @param mobileNum Mobile Number

     * @param address Address

     * @param userPassword Encrypted Password

     * @param registrationDate Registration Date

     * @param role Role

     * @param otp One Time Password

     * @param verified Verification Status

     * @param isActive Account Status

     */

    public UserEntity(

            String userId,

            String userName,

            LocalDate userDOB,

            String gender,

            String userEmail,

            String mobileNum,

            String address,

            String userPassword,

            LocalDate registrationDate,

            String role,

            String otp,

            boolean verified,

            boolean isActive) {


        super();

        this.userId = userId;

        this.userName = userName;

        this.userDOB = userDOB;

        this.gender = gender;

        this.userEmail = userEmail;

        this.mobileNum = mobileNum;

        this.address = address;

        this.userPassword = userPassword;

        this.registrationDate = registrationDate;

        this.role = role;

        this.otp = otp;

        this.verified = verified;

        this.isActive = isActive;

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

     * @return User Name

     */

    public String getUserName() {

        return userName;

    }


    /**

     * Sets User Name.

     *

     * @param userName User Name

     */

    public void setUserName(String userName) {

        this.userName = userName;

    }


    /**

     * Retrieves Date of Birth.

     *

     * @return User Date of Birth

     */

    public LocalDate getUserDOB() {

        return userDOB;

    }


    /**

     * Sets Date of Birth.

     *

     * @param userDOB User Date of Birth

     */

    public void setUserDOB(LocalDate userDOB) {

        this.userDOB = userDOB;

    }


    /**

     * Retrieves Gender.

     *

     * @return User Gender

     */

    public String getGender() {

        return gender;

    }


    /**

     * Sets Gender.

     *

     * @param gender User Gender

     */

    public void setGender(String gender) {

        this.gender = gender;

    }


    /**

     * Retrieves Email Address.

     *

     * @return User Email Address

     */

    public String getUserEmail() {

        return userEmail;

    }


    /**

     * Sets Email Address.

     *

     * @param userEmail User Email Address

     */

    public void setUserEmail(String userEmail) {

        this.userEmail = userEmail;

    }


    /**

     * Retrieves Mobile Number.

     *

     * @return Mobile Number

     */

    public String getMobileNum() {

        return mobileNum;

    }


    /**

     * Sets Mobile Number.

     *

     * @param mobileNum Mobile Number

     */

    public void setMobileNum(String mobileNum) {

        this.mobileNum = mobileNum;

    }


    /**

     * Retrieves Address.

     *

     * @return User Address

     */

    public String getAddress() {

        return address;

    }


    /**

     * Sets Address.

     *

     * @param address User Address

     */

    public void setAddress(String address) {

        this.address = address;

    }


    /**

     * Retrieves Encrypted Password.

     *

     * @return Encoded Password

     */

    public String getUserPassword() {

        return userPassword;

    }


    /**

     * Sets Encrypted Password.

     *

     * @param userPassword Encoded Password

     */

    public void setUserPassword(String userPassword) {

        this.userPassword = userPassword;

    }


    /**

     * Retrieves Registration Date.

     *

     * @return Registration Date

     */

    public LocalDate getRegistrationDate() {

        return registrationDate;

    }


    /**

     * Sets Registration Date.

     *

     * @param registrationDate Registration Date

     */

    public void setRegistrationDate(LocalDate registrationDate) {

        this.registrationDate = registrationDate;

    }


    /**

     * Retrieves User Role.

     *

     * @return User Role

     */

    public String getRole() {

        return role;

    }


    /**

     * Sets User Role.

     *

     * @param role User Role

     */

    public void setRole(String role) {

        this.role = role;

    }


    /**

     * Retrieves OTP.

     *

     * @return One Time Password

     */

    public String getOtp() {

        return otp;

    }


    /**

     * Sets OTP.

     *

     * @param otp One Time Password

     */

    public void setOtp(String otp) {

        this.otp = otp;

    }


    /**

     * Retrieves Verification Status.

     *

     * @return Verification Status

     */

    public boolean getVerified() {

        return verified;

    }


    /**

     * Sets Verification Status.

     *

     * @param verified Verification Status

     */

    public void setVerified(boolean verified) {

        this.verified = verified;

    }


    /**

     * Retrieves Account Status.

     *

     * @return Account Status

     */

    public boolean getIsActive() {

        return isActive;

    }


    /**

     * Sets Account Status.

     *

     * @param isActive Account Status

     */

    public void setIsActive(boolean isActive) {

        this.isActive = isActive;

    }

}
 