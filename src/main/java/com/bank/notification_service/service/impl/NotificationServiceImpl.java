package com.bank.notification_service.service.impl;

import com.bank.notification_service.dto.NotificationRequestDto;
import com.bank.notification_service.exception.NotificationException;
import com.bank.notification_service.model.Notification;
import com.bank.notification_service.repository.NotificationRepository;
import com.bank.notification_service.service.NotificationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;

    public NotificationServiceImpl(NotificationRepository repository) {
        this.repository = repository;
    }

    @Override
    public Notification sendNotification(NotificationRequestDto dto) {

        if (dto.getMessage() == null || dto.getMessage().isEmpty()) {
            throw new NotificationException("Message cannot be empty");
        }

        if (dto.getType() == null || dto.getType().isEmpty()) {
            throw new NotificationException("Type is required");
        }


        if ("EMAIL".equalsIgnoreCase(dto.getType()) && (dto.getEmail() == null || dto.getEmail().isEmpty())) {
            throw new NotificationException("Email is required for EMAIL type");
        }

        if ("SMS".equalsIgnoreCase(dto.getType()) && (dto.getPhone() == null || dto.getPhone().isEmpty())) {
            throw new NotificationException("Phone is required for SMS type");
        }

        Notification notification = Notification.builder()
                .message(dto.getMessage())
                .type(dto.getType())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(notification);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }
}