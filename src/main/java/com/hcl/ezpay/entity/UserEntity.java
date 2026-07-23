package com.hcl.ezpay.entity;
 
import java.time.LocalDate;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
/**
* Entity class representing user information in EzPay application.
*
* This class is mapped to the USERS_TAB table in Oracle database.
* It stores user registration, login, verification, and profile details.
*
* @author HCL
* @version 1.0
*/
@Entity
@Table(name = "users_tab")
public class UserEntity {
 
    /**
     * Unique User ID generated for each user.
     * Primary key of USERS_TAB table.
     */
    @Id
    @Column(name = "user_id")
    private String userId;
 
    /**
     * Full name of the user.
     */
    @Column(name = "user_name")
    private String userName;
 
    /**
     * Date of birth of the user.
     */
    @Column(name = "user_dob")
    private LocalDate userDOB;
 
    /**
     * Gender of the user.
     */
    @Column(name = "gender")
    private String gender;
 
    /**
     * Email address of the user.
     * Used for login and OTP verification.
     */
    @Column(name = "user_email")
    private String userEmail;
 
    /**
     * Mobile number of the user.
     */
    @Column(name = "mobile_num")
    private String mobileNum;
 
    /**
     * Residential address of the user.
     */
    @Column(name = "address")
    private String address;
 
    /**
     * Encrypted password of the user.
     */
    @Column(name = "user_password")
    private String userPassword;
 
    /**
     * Date on which the user registered.
     */
    @Column(name = "registration_date")
    private LocalDate registrationDate;
 
    /**
     * Role assigned to the user.
     * Example: USER, ADMIN
     */
    @Column(name = "role")
    private String role;
 
    /**
     * One Time Password generated for user verification.
     */
    @Column(name = "otp")
    private String otp;
 
    /**
     * Indicates whether the user account is verified.
     * true = Verified
     * false = Not Verified
     */
    @Column(name = "verified")
    private boolean verified;
 
    /**
     * Indicates whether the account is active.
     * true = Active
     * false = Inactive
     */
    @Column(name = "isActive")
    private boolean isActive;
 
    /**
     * Default constructor.
     */
    public UserEntity() {
    }
 
    /**
     * Parameterized constructor used to create a UserEntity object.
     *
     * @param userId            Unique User ID
     * @param userName          User full name
     * @param userDOB           User date of birth
     * @param gender            User gender
     * @param userEmail         User email address
     * @param mobileNum         User mobile number
     * @param address           User address
     * @param userPassword      Encoded password
     * @param registrationDate  Registration date
     * @param role              User role
     * @param otp               Generated OTP
     * @param verified          Verification status
     * @param isActive          Account status
     */
    public UserEntity(String userId, String userName, LocalDate userDOB, String gender,
                      String userEmail, String mobileNum, String address,
                      String userPassword, LocalDate registrationDate,
                      String role, String otp, boolean verified, boolean isActive) {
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
     * Returns user ID.
     *
     * @return userId
     */
    public String getUserId() {
        return userId;
    }
 
    /**
     * Sets user ID.
     *
     * @param userId User ID
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }
 
    /**
     * Returns user name.
     *
     * @return userName
     */
    public String getUserName() {
        return userName;
    }
 
    /**
     * Sets user name.
     *
     * @param userName User name
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }
 
    /**
     * Returns user date of birth.
     *
     * @return userDOB
     */
    public LocalDate getUserDOB() {
        return userDOB;
    }
 
    /**
     * Sets user date of birth.
     *
     * @param userDOB User date of birth
     */
    public void setUserDOB(LocalDate userDOB) {
        this.userDOB = userDOB;
    }
 
    /**
     * Returns gender.
     *
     * @return gender
     */
    public String getGender() {
        return gender;
    }
 
    /**
     * Sets gender.
     *
     * @param gender User gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }
 
    /**
     * Returns email address.
     *
     * @return userEmail
     */
    public String getUserEmail() {
        return userEmail;
    }
 
    /**
     * Sets email address.
     *
     * @param userEmail User email
     */
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
 
    /**
     * Returns mobile number.
     *
     * @return mobileNum
     */
    public String getMobileNum() {
        return mobileNum;
    }
 
    /**
     * Sets mobile number.
     *
     * @param mobileNum Mobile number
     */
    public void setMobileNum(String mobileNum) {
        this.mobileNum = mobileNum;
    }
 
    /**
     * Returns user address.
     *
     * @return address
     */
    public String getAddress() {
        return address;
    }
 
    /**
     * Sets user address.
     *
     * @param address User address
     */
    public void setAddress(String address) {
        this.address = address;
    }
 
    /**
     * Returns encoded password.
     *
     * @return userPassword
     */
    public String getUserPassword() {
        return userPassword;
    }
 
    /**
     * Sets encoded password.
     *
     * @param userPassword Encoded password
     */
    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }
 
    /**
     * Returns registration date.
     *
     * @return registrationDate
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
 
    /**
     * Sets registration date.
     *
     * @param registrationDate Registration date
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
 
    /**
     * Returns user role.
     *
     * @return role
     */
    public String getRole() {
        return role;
    }
 
    /**
     * Sets user role.
     *
     * @param role User role
     */
    public void setRole(String role) {
        this.role = role;
    }
 
    /**
     * Returns OTP.
     *
     * @return otp
     */
    public String getOtp() {
        return otp;
    }
 
    /**
     * Sets OTP.
     *
     * @param otp Generated OTP
     */
    public void setOtp(String otp) {
        this.otp = otp;
    }
 
    /**
     * Returns verification status.
     *
     * @return verified
     */
    public boolean getVerified() {
        return verified;
    }
 
    /**
     * Sets verification status.
     *
     * @param verified Verification status
     */
    public void setVerified(boolean verified) {
        this.verified = verified;
    }
 
    /**
     * Returns account active status.
     *
     * @return isActive
     */
    public boolean getIsActive() {
        return isActive;
    }
 
    /**
     * Sets account active status.
     *
     * @param isActive Account status
     */
    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }
}
 