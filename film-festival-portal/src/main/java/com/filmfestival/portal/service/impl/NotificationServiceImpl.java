package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.filmfestival.portal.model.Notification;
import com.filmfestival.portal.repository.NotificationRepository;
import com.filmfestival.portal.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<Notification> getNotificationsByUser(Long userId) {
        return notificationRepository.findByRecipientIdOrderByCreatedAtDesc(userId);
    }
}