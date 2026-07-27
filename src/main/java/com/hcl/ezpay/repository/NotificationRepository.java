package com.hcl.ezpay.repository;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;


import com.hcl.ezpay.entity.NotificationEntity;


/**

* ============================================================================

* Notification Repository

* ============================================================================

*

* Repository interface responsible for performing

* database operations related to NotificationEntity.

*

* By extending JpaRepository, this repository provides:

* - Save Operations

* - Update Operations

* - Delete Operations

* - Find By ID Operations

* - Find All Operations

* - Pagination Support

* - Sorting Support

*

* Additional custom query methods are provided

* for notification-specific business requirements.

*

* ============================================================================

*/

public interface NotificationRepository

        extends JpaRepository<NotificationEntity, Long> {


    /**

     * =========================================================================

     * Find Notifications By User ID

     * =========================================================================

     *

     * Retrieves all notifications belonging

     * to a specific user.

     *

     * Results are sorted in descending order

     * based on notification creation date.

     *

     * Latest notifications appear first.

     *

     * Commonly used for:

     * - Notification Center

     * - User Dashboard

     * - Alert Management

     * - Activity Tracking

     *

     * @param userId Unique User Identifier

     * @return List of notifications ordered by creation date descending

     */

    List<NotificationEntity> findByUserIdOrderByCreatedDateDesc(

            String userId);


}
 