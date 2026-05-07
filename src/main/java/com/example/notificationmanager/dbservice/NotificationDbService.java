package com.example.notificationmanager.dbservice;

import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.NotificationRequestDto;

import java.util.Optional;
import java.util.UUID;

public interface NotificationDbService {
    Notification save(Notification request);
    Optional<Notification> findById(UUID id);
}
