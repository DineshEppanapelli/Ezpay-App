package com.hcl.ezpay.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "users_tab")
public class UserEntity {
 
    @Id
    @Column(name = "user_id")
    private String userId;
 
    @Column(name = "user_name")
    private String userName;
    
    @Column (name="user_dob")
    private LocalDate userDOB;
    
    @Column (name="gender")
    private String gender;
 
    @Column(name = "user_email")
    private String userEmail;
    
    @Column (name="mobile_num")
    private String mobileNum;
    
    @Column (name="address")
    private String address;
 
    @Column(name = "user_password")
    private String userPassword;
 
    @Column(name = "registration_date")
    private LocalDate registrationDate;
 
    @Column(name = "role")
    private String role;
 
 
    @Column(name = "otp")
    private String otp;
 
    @Column(name = "verified")
    private boolean verified;
    
    @Column (name="isActive")
    private boolean isActive;
	
	public UserEntity() {}
	
	

	public UserEntity(String userId, String userName, LocalDate userDOB, String gender, String userEmail,
			String mobileNum, String address, String userPassword, LocalDate registrationDate, String role, String otp,
			boolean verified, boolean isActive) {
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



	public String getUserId() {
		return userId;
	}



	public void setUserId(String userId) {
		this.userId = userId;
	}



	public String getUserName() {
		return userName;
	}



	public void setUserName(String userName) {
		this.userName = userName;
	}



	public LocalDate getUserDOB() {
		return userDOB;
	}



	public void setUserDOB(LocalDate userDOB) {
		this.userDOB = userDOB;
	}



	public String getGender() {
		return gender;
	}



	public void setGender(String gender) {
		this.gender = gender;
	}



	public String getUserEmail() {
		return userEmail;
	}



	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}



	public String getMobileNum() {
		return mobileNum;
	}



	public void setMobileNum(String mobileNum) {
		this.mobileNum = mobileNum;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public String getUserPassword() {
		return userPassword;
	}



	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}



	public LocalDate getRegistrationDate() {
		return registrationDate;
	}



	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}



	public String getRole() {
		return role;
	}



	public void setRole(String role) {
		this.role = role;
	}



	public String getOtp() {
		return otp;
	}



	public void setOtp(String otp) {
		this.otp = otp;
	}



	public boolean getVerified() {
		return verified;
	}

	public void setVerified(boolean verified) {
		this.verified = verified;
	}

	public boolean getIsActive() {
		return isActive;
	}

	public void setISActive(boolean isActive) {
		this.isActive = isActive;
	}


	
	
	

}
