package com.hcl.ezpay.dto;


/**

* ============================================================================

* User Dashboard DTO

* ============================================================================

*

* This Data Transfer Object (DTO) is used to transfer

* dashboard-related information from the backend service

* layer to the frontend user dashboard.

*

* Dashboard Information Includes:

* - User Details

* - Account Information

* - IFSC Information

* - UPI Information

* - Available Balance

* - Transaction Statistics

* - Total Sent Amount

* - Total Received Amount

*

* This DTO is primarily used by:

* - User Dashboard Page

* - Account Summary Section

* - Banking Overview Components

*

* ============================================================================

*/

public class UserDashboardDto {


    /**

     * Registered User Name.

     */

    private String userName;


    /**

     * User Bank Account Number.

     */

    private Long accountNumber;


    /**

     * Bank IFSC Code.

     */

    private String ifscCode;


    /**

     * User UPI ID.

     */

    private String upiId;


    /**

     * Current Available Account Balance.

     */

    private double balance;


    /**

     * Total Number Of Transactions

     * performed by the user.

     */

    private Long totalTransactions;


    /**

     * Total Amount Sent By User.

     */

    private double totalSent;


    /**

     * Total Amount Received By User.

     */

    private double totalReceived;


    /**

     * Retrieves User Name.

     *

     * @return User Name

     */

    public String getUserName() {

        return userName;

    }


    /**

     * Sets User Name.

     *

     * @param userName User Name

     */

    public void setUserName(String userName) {

        this.userName = userName;

    }


    /**

     * Retrieves Account Number.

     *

     * @return Bank Account Number

     */

    public Long getAccountNumber() {

        return accountNumber;

    }


    /**

     * Sets Account Number.

     *

     * @param accountNumber Bank Account Number

     */

    public void setAccountNumber(Long accountNumber) {

        this.accountNumber = accountNumber;

    }


    /**

     * Retrieves Current Balance.

     *

     * @return Available Balance

     */

    public double getBalance() {

        return balance;

    }


    /**

     * Sets Current Balance.

     *

     * @param balance Available Balance

     */

    public void setBalance(double balance) {

        this.balance = balance;

    }


    /**

     * Retrieves Total Transactions Count.

     *

     * @return Total Transactions

     */

    public Long getTotalTransactions() {

        return totalTransactions;

    }


    /**

     * Sets Total Transactions Count.

     *

     * @param totalTransactions Total Transactions

     */

    public void setTotalTransactions(Long totalTransactions) {

        this.totalTransactions = totalTransactions;

    }


    /**

     * Retrieves Total Sent Amount.

     *

     * @return Total Amount Sent

     */

    public double getTotalSent() {

        return totalSent;

    }


    /**

     * Sets Total Sent Amount.

     *

     * @param totalSent Total Amount Sent

     */

    public void setTotalSent(double totalSent) {

        this.totalSent = totalSent;

    }


    /**

     * Retrieves Total Received Amount.

     *

     * @return Total Amount Received

     */

    public double getTotalReceived() {

        return totalReceived;

    }


    /**

     * Sets Total Received Amount.

     *

     * @param totalReceived Total Amount Received

     */

    public void setTotalReceived(double totalReceived) {

        this.totalReceived = totalReceived;

    }


    /**

     * Retrieves IFSC Code.

     *

     * @return Bank IFSC Code

     */

    public String getIfscCode() {

        return ifscCode;

    }


    /**

     * Sets IFSC Code.

     *

     * @param ifscCode Bank IFSC Code

     */

    public void setIfscCode(String ifscCode) {

        this.ifscCode = ifscCode;

    }


    /**

     * Retrieves UPI ID.

     *

     * @return User UPI ID

     */

    public String getUpiId() {

        return upiId;

    }


    /**

     * Sets UPI ID.

     *

     * @param upiId User UPI ID

     */

    public void setUpiId(String upiId) {

        this.upiId = upiId;

    }


}
 