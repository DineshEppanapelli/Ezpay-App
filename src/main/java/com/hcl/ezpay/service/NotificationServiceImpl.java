package com.hcl.ezpay.service;


import java.time.LocalDateTime;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import com.hcl.ezpay.entity.NotificationEntity;

import com.hcl.ezpay.repository.NotificationRepository;


/**

* ============================================================================

* Notification Service Implementation

* ============================================================================

*

* This service implementation contains all business logic

* related to notification management within the EZPAY application.

*

* Features:

* - Create Notifications

* - Retrieve User Notifications

* - Mark Notifications As Read

*

* Notifications are used throughout the application

* to inform users about:

* - Money Transfers

* - Bill Payments

* - Login Activities

* - Account Updates

* - System Alerts

*

* This class acts as the bridge between

* the Controller Layer and Repository Layer.

*

* ============================================================================

*/

@Service

public class NotificationServiceImpl implements NotificationService {


    /**

     * Repository dependency responsible for

     * notification-related database operations.

     */

    @Autowired

    private NotificationRepository notificationRepository;


    /**

     * =========================================================================

     * Save Notification

     * =========================================================================

     *

     * Creates and stores a new notification

     * for a specific user.

     *

     * Notification Details Include:

     * - User ID

     * - Notification Message

     * - Read Status

     * - Creation Timestamp

     *

     * Newly created notifications are marked

     * as unread by default.

     *

     * @param userId Unique User Identifier

     * @param message Notification Message

     * @return Saved Notification Entity

     */

    @Override

    public NotificationEntity saveNotification(

            String userId,

            String message) {


        NotificationEntity notification =

                new NotificationEntity();


        notification.setUserId(userId);


        notification.setNotificationMessage(message);


        notification.setIsRead(false);


        notification.setCreatedDate(

                LocalDateTime.now());


        return notificationRepository.save(notification);

    }


    /**

     * =========================================================================

     * Get User Notifications

     * =========================================================================

     *

     * Retrieves all notifications associated

     * with a specific user.

     *

     * Notifications are returned in descending

     * order of creation date, ensuring the most

     * recent notifications appear first.

     *

     * @param userId Unique User Identifier

     * @return List of user notifications

     */

    @Override

    public List<NotificationEntity> getNotificationsByUserId(

            String userId) {


        return notificationRepository

                .findByUserIdOrderByCreatedDateDesc(userId);

    }


    /**

     * =========================================================================

     * Mark Notification As Read

     * =========================================================================

     *

     * Updates a notification's status from

     * unread to read.

     *

     * This operation is typically performed

     * when a user opens or views a notification.

     *

     * Validation Includes:

     * - Notification Existence Check

     *

     * @param notificationId Unique Notification Identifier

     */

    @Override

    public void markAsRead(Long notificationId) {


        NotificationEntity notification =

                notificationRepository

                        .findById(notificationId)

                        .orElseThrow(() ->

                                new RuntimeException(

                                        "Notification Not Found"));


        notification.setIsRead(true);


        notificationRepository.save(notification);

    }

}
 