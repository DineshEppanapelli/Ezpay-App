package com.hcl.ezpay.entity;


import java.time.LocalDateTime;


import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.Table;


@Entity

@Table(name = "TRANSACTION_TAB")

public class TransactionEntity {


    @Id

    private String transactionId;


    private Long sendersAccountNumber;


    private Long reciversAccountNumber;


    private String sendersName;


    private String reciversName;


    private Double amount;


    private LocalDateTime paymentTime;


    private String paymentMethod;


    private String transactionType;


    private String status;
    
    private String senderUpiId;
    
    private String reciversUpiId;
    
    private String remarks;

    public TransactionEntity() {

        super();

    }


    public String getTransactionId() {

        return transactionId;

    }


    public void setTransactionId(String transactionId) {

        this.transactionId = transactionId;

    }


    public Long getSendersAccountNumber() {

        return sendersAccountNumber;

    }


    public void setSendersAccountNumber(Long sendersAccountNumber) {

        this.sendersAccountNumber = sendersAccountNumber;

    }


    public Long getReciversAccountNumber() {

        return reciversAccountNumber;

    }


    public void setReciversAccountNumber(Long reciversAccountNumber) {

        this.reciversAccountNumber = reciversAccountNumber;

    }


    public String getSendersName() {

        return sendersName;

    }


    public void setSendersName(String sendersName) {

        this.sendersName = sendersName;

    }


    public String getReciversName() {

        return reciversName;

    }


    public void setReciversName(String reciversName) {

        this.reciversName = reciversName;

    }


    public Double getAmount() {

        return amount;

    }


    public void setAmount(Double amount) {

        this.amount = amount;

    }


    public LocalDateTime getPaymentTime() {

        return paymentTime;

    }


    public void setPaymentTime(LocalDateTime paymentTime) {

        this.paymentTime = paymentTime;

    }


    public String getPaymentMethod() {

        return paymentMethod;

    }


    public void setPaymentMethod(String paymentMethod) {

        this.paymentMethod = paymentMethod;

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


	public String getSenderUpiId() {
		return senderUpiId;
	}


	public void setSenderUpiId(String senderUpiId) {
		this.senderUpiId = senderUpiId;
	}


	public String getReciversUpiId() {
		return reciversUpiId;
	}


	public void setReciversUpiId(String reciversUpiId) {
		this.reciversUpiId = reciversUpiId;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
    
	

}
 