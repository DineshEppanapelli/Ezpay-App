package com.hcl.ezpay.dto;


import java.time.LocalDateTime;


public class TransactionDTO {


    private String transactionId;


    private Double amount;


    private String transactionType;


    private String status;


    private String paymentMethod;


    private String senderName;


    private String receiverName;


    private Long senderAccountNumber;


    private Long receiverAccountNumber;


    private String senderUpiId;


    private String receiverUpiId;


    private String remarks;


    private LocalDateTime paymentTime;


	public String getTransactionId() {
		return transactionId;
	}


	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}


	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public String getTransactionType() {
		return transactionType;
	}


	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getPaymentMethod() {
		return paymentMethod;
	}


	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}


	public String getSenderName() {
		return senderName;
	}


	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}


	public String getReceiverName() {
		return receiverName;
	}


	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}


	public Long getSenderAccountNumber() {
		return senderAccountNumber;
	}


	public void setSenderAccountNumber(Long senderAccountNumber) {
		this.senderAccountNumber = senderAccountNumber;
	}


	public Long getReceiverAccountNumber() {
		return receiverAccountNumber;
	}


	public void setReceiverAccountNumber(Long receiverAccountNumber) {
		this.receiverAccountNumber = receiverAccountNumber;
	}


	public String getSenderUpiId() {
		return senderUpiId;
	}


	public void setSenderUpiId(String senderUpiId) {
		this.senderUpiId = senderUpiId;
	}


	public String getReceiverUpiId() {
		return receiverUpiId;
	}


	public void setReceiverUpiId(String receiverUpiId) {
		this.receiverUpiId = receiverUpiId;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public LocalDateTime getPaymentTime() {
		return paymentTime;
	}


	public void setPaymentTime(LocalDateTime paymentTime) {
		this.paymentTime = paymentTime;
	}


    // getters setters
    
    

}
 