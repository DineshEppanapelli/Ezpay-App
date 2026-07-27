package com.hcl.ezpay.controller;


import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


import com.hcl.ezpay.entity.NotificationEntity;

import com.hcl.ezpay.service.NotificationService;


/**

* ============================================================================

* Notification Controller

* ============================================================================

*

* This controller handles all notification-related operations

* within the EZPAY application.

*

* Features:

* - View User Notifications

* - Mark Notifications As Read

*

* The controller acts as an API layer between

* frontend requests and notification service operations.

*

* ============================================================================

*/

@RestController

@RequestMapping("/notification")

@CrossOrigin("*")

public class NotificationController {


    /**

     * Service dependency responsible for

     * notification management operations.

     */

    @Autowired

    private NotificationService notificationService;


    /**

     * =========================================================================

     * Get User Notifications

     * =========================================================================

     *

     * Retrieves all notifications associated

     * with the specified user.

     *

     * Notifications may include:

     * - Login Alerts

     * - Account Updates

     * - Payment Notifications

     * - Transaction Status Updates

     * - System Messages

     *

     * @param userId Unique User Identifier

     * @return List of user notifications

     */

    @GetMapping("/{userId}")

    public List<NotificationEntity> getNotifications(

            @PathVariable String userId) {


        return notificationService.getNotificationsByUserId(userId);

    }


    /**

     * =========================================================================

     * Mark Notification As Read

     * =========================================================================

     *

     * Updates the notification status from

     * unread to read.

     *

     * This API is typically called when a user

     * opens or views a notification.

     *

     * @param notificationId Unique Notification Identifier

     * @return Status message indicating successful update

     */

    @PutMapping("/read/{notificationId}")

    public String markAsRead(

            @PathVariable Long notificationId) {


        notificationService.markAsRead(notificationId);


        return "Notification marked as read";

    }

}
 