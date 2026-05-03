package com.bank.notification_service.controller;

import com.bank.notification_service.dto.NotificationRequestDto;
import com.bank.notification_service.model.Notification;
import com.bank.notification_service.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@Tag(name = "Notification API", description = "Handles notification operations")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @Operation(summary = "Send a notification")
    @PostMapping
    public ResponseEntity<Notification> sendNotification(@Valid @RequestBody NotificationRequestDto request) {
        Notification notification = service.sendNotification(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(notification);
    }

    @Operation(summary = "Get all notifications")
    @GetMapping
    public List<Notification> getAllNotifications() {
        return service.getAllNotifications();
    }
}