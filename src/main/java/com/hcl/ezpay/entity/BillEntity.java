package com.hcl.ezpay.entity;


import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity

@Table(name = "bill_tab")

public class BillEntity {


    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long billId;


    private String userId;


    private String billName;


    private String category;


    private Double amount;


    private LocalDate dueDate;


    private String status; // PENDING, PAID


    private LocalDateTime createdDate;


    public BillEntity() {
    	
    }


	public Long getBillId() {
		return billId;
	}


	public void setBillId(Long billId) {
		this.billId = billId;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getBillName() {
		return billName;
	}


	public void setBillName(String billName) {
		this.billName = billName;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public LocalDate getDueDate() {
		return dueDate;
	}


	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public LocalDateTime getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
    
    

}
 
