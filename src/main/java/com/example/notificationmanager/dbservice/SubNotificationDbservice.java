package com.example.notificationmanager.dbservice;

import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;

import java.util.Optional;

public interface SubNotificationDbservice  {
SubNotification save(SubNotification request);
Optional<SubNotification> findByName(String name);

}
