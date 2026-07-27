package com.hcl.ezpay.service;


import java.util.List;


import com.hcl.ezpay.entity.NotificationEntity;


/**

* ============================================================================

* Notification Service

* ============================================================================

*

* This service interface defines all notification-related

* business operations within the EZPAY application.

*

* Features:

* - Create Notifications

* - Retrieve User Notifications

* - Mark Notifications As Read

*

* The implementation of this interface handles

* notification management for various application events.

*

* Notification Events May Include:

* - User Login

* - Money Transfers

* - Bill Payments

* - Account Updates

* - System Alerts

*

* ============================================================================

*/

public interface NotificationService {


    /**

     * =========================================================================

     * Save Notification

     * =========================================================================

     *

     * Creates and stores a new notification

     * for a specific user.

     *

     * Commonly used for:

     * - Login Alerts

     * - Transaction Notifications

     * - Bill Payment Notifications

     * - Account Activity Updates

     *

     * @param userId Unique User Identifier

     * @param message Notification Message

     * @return Saved Notification Entity

     */

    NotificationEntity saveNotification(

            String userId,

            String message);


    /**

     * =========================================================================

     * Get User Notifications

     * =========================================================================

     *

     * Retrieves all notifications associated

     * with a specific user.

     *

     * Notifications are generally returned

     * in descending order of creation date.

     *

     * @param userId Unique User Identifier

     * @return List of user notifications

     */

    List<NotificationEntity> getNotificationsByUserId(

            String userId);


    /**

     * =========================================================================

     * Mark Notification As Read

     * =========================================================================

     *

     * Updates the notification status

     * from unread to read.

     *

     * Used when a user views

     * a notification.

     *

     * @param notificationId Unique Notification Identifier

     */

    void markAsRead(

            Long notificationId);


}
 