package com.hcl.ezpay.entity;
 

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
 
/**
* Entity class representing bank account details of a user.
*
* This class is mapped to the BANK_ACCOUNT table in the database.
* It stores banking and KYC information associated with a user.
*
* @author HCL
* @version 1.0
*/
@Entity
@Table(name = "BANKACCOUNT_TAB")
public class BankAccountEntity {
 
    /**
     * Unique Bank Account record ID.
     * Primary key of BANK_ACCOUNT table.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_seq_gen")
    @SequenceGenerator(
            name = "bank_seq_gen",
            sequenceName = "BANK_SEQ",
            allocationSize = 1
    )
 
    private Long bankId;
 
    /**
     * User ID associated with the bank account.
     */
    @Column(name = "user_id")
    private String userId;
 
    /**
     * Aadhaar number of the account holder.
     */
    @Column(name="user_name")
    private String userName;
    
    @Column(name = "adhar_number")
    private String adharNumber;
 
    /**
     * PAN card number of the account holder.
     */
    @Column(name = "pan_number")
    private String panNumber;
    
    @Column(name="profile_pic")
    private byte[] profilePic;
 
    /**
     * Bank account number.
     */
    @Column(name = "account_number")
    private long accountNumber;
 
    /**
     * IFSC code of the bank branch.
     */
    @Column(name = "ifsc_code")
    private String ifscCode;
 
    /**
     * Name of the bank branch.
     */
    @Column(name = "branch_name")
    private String branchName;
 
    /**
     * UPI ID linked with the bank account.
     */
    @Column(name = "upi_id")
    private String upiId;
 
    
    @Column(name="balance")
    private double balance;
    
    @Column (name="pin")
    private Long pin;
    /**
     * Default constructor.
     */
    public BankAccountEntity() {
    }
 
    /**
     * Parameterized constructor to initialize bank account details.
     *
     * @param bankId        Unique bank record ID
     * @param userId        User ID
     * @param adharNumber   Aadhaar number
     * @param panNumber     PAN number
     * @param profilePic    Profile Picture
     * @param accountNumber Bank account number
     * @param ifscCode      IFSC code
     * @param branchName    Branch name
     * @param upiId         UPI ID
     * @param balance       Balance
     * @param pin           Pin
     */
    
    public BankAccountEntity(Long bankId, String userId, String userName, String adharNumber, String panNumber,
			byte[] profilePic, long accountNumber, String ifscCode, String branchName, String upiId, double balance,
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
     * Returns bank record ID.
     *
     * @return bankId
     */
    public Long getBankId() {
        return bankId;
    }

	

	/**
     * Sets bank record ID.
     *
     * @param bankId Bank record ID
     */
    public void setBankId(Long bankId) {
        this.bankId = bankId;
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
     * Returns Aadhaar number.
     *
     * @return adharNumber
     */
    public String getAdharNumber() {
        return adharNumber;
    }
 
    /**
     * Sets Aadhaar number.
     *
     * @param adharNumber Aadhaar number
     */
    public void setAdharNumber(String adharNumber) {
        this.adharNumber = adharNumber;
    }
 
    /**
     * Returns PAN number.
     *
     * @return panNumber
     */
    public String getPanNumber() {
        return panNumber;
    }
 
    /**
     * Sets PAN number.
     *
     * @param panNumber PAN number
     */
    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }
 
    /**
    * Returns the user's profile picture.
    *
    * @return profile picture as byte array
    */
    public byte[] getProfilePic() {
        return profilePic;
    }
     
    /**
    * Sets the user's profile picture.
    *
    * @param profilePic profile picture as byte array
    */
    public void setProfilePic(byte[] profilePic) {
        this.profilePic = profilePic;
    }
     

	/**
     * Returns account number.
     *
     * @return accountNumber
     */
    public long getAccountNumber() {
        return accountNumber;
    }
 
    /**
     * Sets account number.
     *
     * @param accountNumber Account number
     */
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }
 
    /**
     * Returns IFSC code.
     *
     * @return ifscCode
     */
    public String getIfscCode() {
        return ifscCode;
    }
 
    /**
     * Sets IFSC code.
     *
     * @param ifscCode IFSC code
     */
    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }
 
    /**
     * Returns branch name.
     *
     * @return branchName
     */
    public String getBranchName() {
        return branchName;
    }
 
    /**
     * Sets branch name.
     *
     * @param branchName Branch name
     */
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
 
    /**
     * Returns UPI ID.
     *
     * @return upiId
     */
    public String getUpiId() {
        return upiId;
    }
 
    /**
     * Sets UPI ID.
     *
     * @param upiId UPI ID
     */
    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Long getPin() {
		return pin;
	}

	public void setPin(Long pin) {
		this.pin = pin;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	
    
    
    
}
 