package com.filmfestival.portal.service;

import java.util.List;

import com.filmfestival.portal.model.Notification;

public interface NotificationService {
    List<Notification> getNotificationsByUser(Long userId);
}