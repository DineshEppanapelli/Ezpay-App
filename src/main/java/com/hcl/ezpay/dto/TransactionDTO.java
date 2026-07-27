package com.hcl.ezpay.dto;


import java.time.LocalDateTime;


/**

* ============================================================================

* Transaction DTO

* ============================================================================

*

* This Data Transfer Object (DTO) is used to transfer

* transaction-related information between the backend

* service layer and frontend transaction modules.

*

* Transaction Information Includes:

* - Transaction Details

* - Sender Information

* - Receiver Information

* - Account Information

* - UPI Information

* - Payment Method

* - Transaction Status

* - Transaction Timestamp

*

* This DTO is primarily used for:

* - Transaction History Page

* - User Dashboard

* - Transaction Reports

*

* ============================================================================

*/

public class TransactionDTO {


    /**

     * Unique Transaction Identifier.

     */

    private String transactionId;


    /**

     * Transaction Amount.

     */

    private Double amount;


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

     * Payment Method Used.

     *

     * Examples:

     * - UPI

     * - BANK_TRANSFER

     */

    private String paymentMethod;


    /**

     * Sender User Name.

     */

    private String senderName;


    /**

     * Receiver User Name.

     */

    private String receiverName;


    /**

     * Sender Account Number.

     */

    private Long senderAccountNumber;


    /**

     * Receiver Account Number.

     */

    private Long receiverAccountNumber;


    /**

     * Sender UPI ID.

     */

    private String senderUpiId;


    /**

     * Receiver UPI ID.

     */

    private String receiverUpiId;


    /**

     * Additional Transaction Remarks.

     */

    private String remarks;


    /**

     * Date and Time when the transaction occurred.

     */

    private LocalDateTime paymentTime;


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

     * Retrieves Sender Name.

     *

     * @return Sender Name

     */

    public String getSenderName() {

        return senderName;

    }


    /**

     * Sets Sender Name.

     *

     * @param senderName Sender Name

     */

    public void setSenderName(String senderName) {

        this.senderName = senderName;

    }


    /**

     * Retrieves Receiver Name.

     *

     * @return Receiver Name

     */

    public String getReceiverName() {

        return receiverName;

    }


    /**

     * Sets Receiver Name.

     *

     * @param receiverName Receiver Name

     */

    public void setReceiverName(String receiverName) {

        this.receiverName = receiverName;

    }


    /**

     * Retrieves Sender Account Number.

     *

     * @return Sender Account Number

     */

    public Long getSenderAccountNumber() {

        return senderAccountNumber;

    }


    /**

     * Sets Sender Account Number.

     *

     * @param senderAccountNumber Sender Account Number

     */

    public void setSenderAccountNumber(Long senderAccountNumber) {

        this.senderAccountNumber = senderAccountNumber;

    }


    /**

     * Retrieves Receiver Account Number.

     *

     * @return Receiver Account Number

     */

    public Long getReceiverAccountNumber() {

        return receiverAccountNumber;

    }


    /**

     * Sets Receiver Account Number.

     *

     * @param receiverAccountNumber Receiver Account Number

     */

    public void setReceiverAccountNumber(Long receiverAccountNumber) {

        this.receiverAccountNumber = receiverAccountNumber;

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

    public String getReceiverUpiId() {

        return receiverUpiId;

    }


    /**

     * Sets Receiver UPI ID.

     *

     * @param receiverUpiId Receiver UPI ID

     */

    public void setReceiverUpiId(String receiverUpiId) {

        this.receiverUpiId = receiverUpiId;

    }


    /**

     * Retrieves Transaction Remarks.

     *

     * @return Remarks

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


    /**

     * Retrieves Transaction Date and Time.

     *

     * @return Payment Timestamp

     */

    public LocalDateTime getPaymentTime() {

        return paymentTime;

    }


    /**

     * Sets Transaction Date and Time.

     *

     * @param paymentTime Payment Timestamp

     */

    public void setPaymentTime(LocalDateTime paymentTime) {

        this.paymentTime = paymentTime;

    }


}
 