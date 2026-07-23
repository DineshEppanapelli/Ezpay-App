package com.hcl.ezpay.dto;


public class UserDashboardDto {


    private String userName;

    private Long accountNumber;
    
    private String ifscCode;
    
    private String upiId;
    
    

    private double balance;


    private Long totalTransactions;

    private double totalSent;

    private double totalReceived;


    public String getUserName() {

        return userName;

    }


    public void setUserName(String userName) {

        this.userName = userName;

    }


    public Long getAccountNumber() {

        return accountNumber;

    }


    public void setAccountNumber(Long accountNumber) {

        this.accountNumber = accountNumber;

    }


    public double getBalance() {

        return balance;

    }


    public void setBalance(double balance) {

        this.balance = balance;

    }


    public Long getTotalTransactions() {

        return totalTransactions;

    }


    public void setTotalTransactions(Long totalTransactions) {

        this.totalTransactions = totalTransactions;

    }


    public double getTotalSent() {

        return totalSent;

    }


    public void setTotalSent(double totalSent) {

        this.totalSent = totalSent;

    }


    public double getTotalReceived() {

        return totalReceived;

    }


    public void setTotalReceived(double totalReceived) {

        this.totalReceived = totalReceived;

    }


	public String getIfscCode() {
		return ifscCode;
	}


	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}


	public String getUpiId() {
		return upiId;
	}


	public void setUpiId(String upiId) {
		this.upiId = upiId;
	}
    
    
}
 