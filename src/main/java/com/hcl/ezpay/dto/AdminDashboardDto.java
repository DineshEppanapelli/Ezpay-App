package com.hcl.ezpay.dto;


/**

* ============================================================================

* Admin Dashboard DTO

* ============================================================================

*

* This Data Transfer Object (DTO) is used to transfer

* dashboard statistics between the service layer and

* controller layer for the Admin Dashboard module.

*

* Dashboard Information Includes:

* - Total Registered Users

* - Total Active Users

* - Total Blocked Users

* - Total Bank Accounts

*

* This DTO helps reduce unnecessary entity exposure

* and provides only the required dashboard data.

*

* ============================================================================

*/

public class AdminDashboardDto {


    /**

     * Total number of registered users

     * available in the system.

     */

    private Long totalUsers;


    /**

     * Total number of active users.

     */

    private Long activeUsers;


    /**

     * Total number of blocked users.

     */

    private Long blockedUsers;


    /**

     * Total number of bank accounts

     * created in the system.

     */

    private Long totalAccounts;


    /**

     * Retrieves the total number of users.

     *

     * @return Total registered users

     */

    public Long getTotalUsers() {


        return totalUsers;

    }


    /**

     * Sets the total number of users.

     *

     * @param totalUsers Total registered users

     */

    public void setTotalUsers(Long totalUsers) {


        this.totalUsers = totalUsers;

    }


    /**

     * Retrieves the total number of active users.

     *

     * @return Total active users

     */

    public Long getActiveUsers() {


        return activeUsers;

    }


    /**

     * Sets the total number of active users.

     *

     * @param activeUsers Total active users

     */

    public void setActiveUsers(Long activeUsers) {


        this.activeUsers = activeUsers;

    }


    /**

     * Retrieves the total number of blocked users.

     *

     * @return Total blocked users

     */

    public Long getBlockedUsers() {


        return blockedUsers;

    }


    /**

     * Sets the total number of blocked users.

     *

     * @param blockedUsers Total blocked users

     */

    public void setBlockedUsers(Long blockedUsers) {


        this.blockedUsers = blockedUsers;

    }


    /**

     * Retrieves the total number of bank accounts.

     *

     * @return Total bank accounts

     */

    public Long getTotalAccounts() {


        return totalAccounts;

    }


    /**

     * Sets the total number of bank accounts.

     *

     * @param totalAccounts Total bank accounts

     */

    public void setTotalAccounts(Long totalAccounts) {


        this.totalAccounts = totalAccounts;

    }

}
 