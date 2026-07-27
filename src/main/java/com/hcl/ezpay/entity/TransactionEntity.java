package com.hcl.ezpay.entity;


import java.time.LocalDateTime;


import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.Table;


/**

* ============================================================================

* Transaction Entity

* ============================================================================

*

* This entity represents a financial transaction

* performed within the EZPAY application.

*

* The entity is mapped to the TRANSACTION_TAB table

* and stores complete transaction information between

* sender and receiver accounts.

*

* Transaction Information Includes:

* - Transaction Identification

* - Sender Details

* - Receiver Details

* - Account Information

* - UPI Information

* - Transaction Amount

* - Transaction Status

* - Payment Method

* - Transaction Time

* - Remarks

*

* This entity is used for:

* - Bank Transfers

* - UPI Transfers

* - Transaction History

* - Account Statements

* - Admin Transaction Monitoring

*

* ============================================================================

*/

@Entity

@Table(name = "TRANSACTION_TAB")

public class TransactionEntity {


    /**

     * Unique Transaction Identifier.

     */

    @Id

    private String transactionId;


    /**

     * Sender Account Number.

     */

    private Long sendersAccountNumber;


    /**

     * Receiver Account Number.

     */

    private Long reciversAccountNumber;


    /**

     * Sender Name.

     */

    private String sendersName;


    /**

     * Receiver Name.

     */

    private String reciversName;


    /**

     * Transaction Amount.

     */

    private Double amount;


    /**

     * Date and Time when the transaction

     * was processed.

     */

    private LocalDateTime paymentTime;


    /**

     * Payment Method Used.

     *

     * Examples:

     * - UPI

     * - BANK_TRANSFER

     */

    private String paymentMethod;


    /**

     * Transaction Type.

     *

     * Examples:

     * - CREDIT

     * - DEBIT

     */

    private String transactionType;


    /**

     * Current Transaction Status.

     *

     * Examples:

     * - SUCCESS

     * - FAILED

     * - PENDING

     */

    private String status;


    /**

     * Sender UPI ID.

     */

    private String senderUpiId;


    /**

     * Receiver UPI ID.

     */

    private String reciversUpiId;


    /**

     * Additional transaction remarks

     * or description.

     */

    private String remarks;


    /**

     * Default Constructor.

     */

    public TransactionEntity() {


        super();

    }


    /**

     * Retrieves Transaction ID.

     *

     * @return Transaction Identifier

     */

    public String getTransactionId() {

        return transactionId;

    }


    /**

     * Sets Transaction ID.

     *

     * @param transactionId Transaction Identifier

     */

    public void setTransactionId(String transactionId) {

        this.transactionId = transactionId;

    }


    /**

     * Retrieves Sender Account Number.

     *

     * @return Sender Account Number

     */

    public Long getSendersAccountNumber() {

        return sendersAccountNumber;

    }


    /**

     * Sets Sender Account Number.

     *

     * @param sendersAccountNumber Sender Account Number

     */

    public void setSendersAccountNumber(Long sendersAccountNumber) {

        this.sendersAccountNumber = sendersAccountNumber;

    }


    /**

     * Retrieves Receiver Account Number.

     *

     * @return Receiver Account Number

     */

    public Long getReciversAccountNumber() {

        return reciversAccountNumber;

    }


    /**

     * Sets Receiver Account Number.

     *

     * @param reciversAccountNumber Receiver Account Number

     */

    public void setReciversAccountNumber(Long reciversAccountNumber) {

        this.reciversAccountNumber = reciversAccountNumber;

    }


    /**

     * Retrieves Sender Name.

     *

     * @return Sender Name

     */

    public String getSendersName() {

        return sendersName;

    }


    /**

     * Sets Sender Name.

     *

     * @param sendersName Sender Name

     */

    public void setSendersName(String sendersName) {

        this.sendersName = sendersName;

    }


    /**

     * Retrieves Receiver Name.

     *

     * @return Receiver Name

     */

    public String getReciversName() {

        return reciversName;

    }


    /**

     * Sets Receiver Name.

     *

     * @param reciversName Receiver Name

     */

    public void setReciversName(String reciversName) {

        this.reciversName = reciversName;

    }


    /**

     * Retrieves Transaction Amount.

     *

     * @return Transaction Amount

     */

    public Double getAmount() {

        return amount;

    }


    /**

     * Sets Transaction Amount.

     *

     * @param amount Transaction Amount

     */

    public void setAmount(Double amount) {

        this.amount = amount;

    }


    /**

     * Retrieves Payment Time.

     *

     * @return Transaction Timestamp

     */

    public LocalDateTime getPaymentTime() {

        return paymentTime;

    }


    /**

     * Sets Payment Time.

     *

     * @param paymentTime Transaction Timestamp

     */

    public void setPaymentTime(LocalDateTime paymentTime) {

        this.paymentTime = paymentTime;

    }


    /**

     * Retrieves Payment Method.

     *

     * @return Payment Method

     */

    public String getPaymentMethod() {

        return paymentMethod;

    }


    /**

     * Sets Payment Method.

     *

     * @param paymentMethod Payment Method

     */

    public void setPaymentMethod(String paymentMethod) {

        this.paymentMethod = paymentMethod;

    }


    /**

     * Retrieves Transaction Type.

     *

     * @return Transaction Type

     */

    public String getTransactionType() {

        return transactionType;

    }


    /**

     * Sets Transaction Type.

     *

     * @param transactionType Transaction Type

     */

    public void setTransactionType(String transactionType) {

        this.transactionType = transactionType;

    }


    /**

     * Retrieves Transaction Status.

     *

     * @return Transaction Status

     */

    public String getStatus() {

        return status;

    }


    /**

     * Sets Transaction Status.

     *

     * @param status Transaction Status

     */

    public void setStatus(String status) {

        this.status = status;

    }


    /**

     * Retrieves Sender UPI ID.

     *

     * @return Sender UPI ID

     */

    public String getSenderUpiId() {

        return senderUpiId;

    }


    /**

     * Sets Sender UPI ID.

     *

     * @param senderUpiId Sender UPI ID

     */

    public void setSenderUpiId(String senderUpiId) {

        this.senderUpiId = senderUpiId;

    }


    /**

     * Retrieves Receiver UPI ID.

     *

     * @return Receiver UPI ID

     */

    public String getReciversUpiId() {

        return reciversUpiId;

    }


    /**

     * Sets Receiver UPI ID.

     *

     * @param reciversUpiId Receiver UPI ID

     */

    public void setReciversUpiId(String reciversUpiId) {

        this.reciversUpiId = reciversUpiId;

    }


    /**

     * Retrieves Transaction Remarks.

     *

     * @return Transaction Remarks

     */

    public String getRemarks() {

        return remarks;

    }


    /**

     * Sets Transaction Remarks.

     *

     * @param remarks Transaction Remarks

     */

    public void setRemarks(String remarks) {

        this.remarks = remarks;

    }


}
 