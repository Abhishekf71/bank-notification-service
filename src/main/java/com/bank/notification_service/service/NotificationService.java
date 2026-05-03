package com.bank.notification_service.service;

import com.bank.notification_service.dto.NotificationRequestDto;
import com.bank.notification_service.model.Notification;

import java.util.List;

public interface NotificationService {

    Notification sendNotification(NotificationRequestDto dto);

    List<Notification> getAllNotifications();
}