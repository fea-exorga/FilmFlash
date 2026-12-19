
package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.filmfestival.portal.exception.ResourceNotFoundException;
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
    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @Override
    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
    }
}
