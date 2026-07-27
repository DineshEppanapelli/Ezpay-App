package com.hcl.ezpay;



import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;


import java.util.Arrays;

import java.util.List;

import java.util.Optional;


import com.hcl.ezpay.entity.NotificationEntity;

import com.hcl.ezpay.repository.NotificationRepository;
import com.hcl.ezpay.service.NotificationServiceImpl;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;


import org.mockito.InjectMocks;

import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;
 

@ExtendWith(MockitoExtension.class)

//Total = 4 JUnit Test Cases

class NotificationServiceImplTest {


    @Mock

    private NotificationRepository notificationRepository;


    @InjectMocks

    private NotificationServiceImpl notificationService;


    private NotificationEntity notification;


    @BeforeEach

    void setUp() {


        notification = new NotificationEntity();

        notification.setNotificationId(1L);

        notification.setUserId("USER1001");

        notification.setNotificationMessage("Money Sent Successfully");

        notification.setIsRead(false);

    }


    @Test

    void testSaveNotification() {


        when(notificationRepository.save(org.mockito.ArgumentMatchers.any(NotificationEntity.class)))

                .thenAnswer(invocation -> invocation.getArgument(0));


        NotificationEntity result =

                notificationService.saveNotification(

                        "USER1001",

                        "Money Sent Successfully");


        assertEquals("USER1001", result.getUserId());

        assertEquals("Money Sent Successfully", result.getNotificationMessage());

        assertEquals(false, result.getIsRead());


        verify(notificationRepository)

                .save(org.mockito.ArgumentMatchers.any(NotificationEntity.class));

    }


    @Test

    void testGetNotificationsByUserId() {


        List<NotificationEntity> notifications =

                Arrays.asList(notification);


        when(notificationRepository

                .findByUserIdOrderByCreatedDateDesc("USER1001"))

                .thenReturn(notifications);


        List<NotificationEntity> result =

                notificationService.getNotificationsByUserId("USER1001");


        assertEquals(1, result.size());

        assertEquals("USER1001", result.get(0).getUserId());


        verify(notificationRepository)

                .findByUserIdOrderByCreatedDateDesc("USER1001");

    }


    @Test

    void testMarkAsRead() {


        when(notificationRepository.findById(1L))

                .thenReturn(Optional.of(notification));


        notificationService.markAsRead(1L);


        assertEquals(true, notification.getIsRead());


        verify(notificationRepository).save(notification);

    }


    @Test

    void testMarkAsRead_NotificationNotFound() {


        when(notificationRepository.findById(1L))

                .thenReturn(Optional.empty());


        RuntimeException exception =

                assertThrows(

                        RuntimeException.class,

                        () -> notificationService.markAsRead(1L));


        assertEquals(

                "Notification Not Found",

                exception.getMessage());

    }

}
 
