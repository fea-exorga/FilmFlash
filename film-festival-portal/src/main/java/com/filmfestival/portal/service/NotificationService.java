
package com.filmfestival.portal.service;

import java.util.List;

import com.filmfestival.portal.model.Notification;

public interface NotificationService {

    Notification createNotification(Notification notification);

    List<Notification> getAllNotifications();

    Notification getNotificationById(Long id);
}
