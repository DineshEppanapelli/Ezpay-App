package com.hcl.ezpay.dto;


import java.time.LocalDateTime;


/**

* ============================================================================

* Admin Transaction DTO

* ============================================================================

*

* This Data Transfer Object (DTO) is used to transfer

* transaction information between the service layer,

* controller layer, and frontend Admin Transaction module.

*

* Transaction Information Includes:

* - Transaction Details

* - Sender Information

* - Receiver Information

* - Account Details

* - UPI Details

* - Transaction Amount

* - Payment Method

* - Transaction Status

* - Remarks

* - Transaction Timestamp

*

* This DTO is primarily used by the

* Admin Transaction Management Page.

*

* ============================================================================

*/

public class AdminTransactionDTO {


    /**

     * Unique Transaction Identifier.

     */

    private String transactionId;


    /**

     * Sender User Name.

     */

    private String senderName;


    /**

     * Receiver User Name.

     */

    private String receiverName;


    /**

     * Sender UPI ID.

     */

    private String senderUpiId;


    /**

     * Receiver UPI ID.

     */

    private String receiverUpiId;


    /**

     * Sender Account Number.

     */

    private Long senderAccountNumber;


    /**

     * Receiver Account Number.

     */

    private Long receiverAccountNumber;


    /**

     * Transaction Amount.

     */

    private Double amount;


    /**

     * Payment Method Used For Transaction.

     *

     * Examples:

     * - UPI

     * - Bank Transfer

     */

    private String paymentMethod;


    /**

     * Transaction Status.

     *

     * Examples:

     * - SUCCESS

     * - FAILED

     * - PENDING

     */

    private String status;


    /**

     * Additional Remarks Related To Transaction.

     */

    private String remarks;


    /**

     * Date And Time At Which

     * Transaction Was Processed.

     */

    private LocalDateTime paymentTime;


    /**

     * Default Constructor.

     */

    public AdminTransactionDTO() {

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


    /**

     * Retrieves Transaction Date And Time.

     *

     * @return Payment Timestamp

     */

    public LocalDateTime getPaymentTime() {

        return paymentTime;

    }


    /**

     * Sets Transaction Date And Time.

     *

     * @param paymentTime Payment Timestamp

     */

    public void setPaymentTime(LocalDateTime paymentTime) {

        this.paymentTime = paymentTime;

    }


}
 