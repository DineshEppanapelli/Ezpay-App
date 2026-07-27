package com.hcl.ezpay.service;


import java.util.List;


import com.hcl.ezpay.dto.AdminDashboardDto;

import com.hcl.ezpay.entity.UserEntity;


/**

* ============================================================================

* Admin Service

* ============================================================================

*

* This service interface defines all administrator-related

* business operations within the EZPAY application.

*

* Features:

* - User Management

* - User Activation

* - User Blocking

* - Account Funding

* - Dashboard Statistics

*

* The implementation of this interface handles

* administrative activities performed by the Admin user.

*

* ============================================================================

*/

public interface AdminService {


    /**

     * =========================================================================

     * Get All Users

     * =========================================================================

     *

     * Retrieves all registered users available

     * in the EZPAY application.

     *

     * Commonly used for:

     * - Admin User Management

     * - User Monitoring

     * - Reporting

     *

     * @return List of registered users

     */

    List<UserEntity> getAllUsers();


    /**

     * =========================================================================

     * Activate User

     * =========================================================================

     *

     * Activates a blocked or inactive user account.

     *

     * After successful activation:

     * - User can log in

     * - User can access application features

     * - User account status becomes active

     *

     * @param userId Unique User Identifier

     * @return Status message

     */

    String activateUser(String userId);


    /**

     * =========================================================================

     * Block User

     * =========================================================================

     *

     * Blocks an active user account.

     *

     * After successful blocking:

     * - User cannot log in

     * - User access is restricted

     * - Account status becomes inactive

     *

     * @param userId Unique User Identifier

     * @return Status message

     */

    String blockUser(String userId);


    /**

     * =========================================================================

     * Add Amount

     * =========================================================================

     *

     * Credits money into a user's bank account.

     *

     * Commonly used for:

     * - Account Maintenance

     * - Testing

     * - Administrative Balance Updates

     *

     * @param userId Unique User Identifier

     * @param amount Amount to be credited

     * @return Status message

     */

    String addAmount(

            String userId,

            Double amount);


    /**

     * =========================================================================

     * Get Admin Dashboard Statistics

     * =========================================================================

     *

     * Retrieves dashboard statistics required

     * for the Admin Dashboard.

     *

     * Dashboard Information Includes:

     * - Total Users

     * - Active Users

     * - Blocked Users

     * - Total Bank Accounts

     *

     * @return AdminDashboardDto containing dashboard statistics

     */

    AdminDashboardDto getDashboard();


}
 