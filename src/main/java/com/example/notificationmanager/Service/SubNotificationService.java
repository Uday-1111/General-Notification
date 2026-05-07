package com.example.notificationmanager.Service;

import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSubNotificationDto;

public interface SubNotificationService {
    String create(SubNotificationRequestDto requestDto);
    String update(UpdateSubNotificationDto request);
}
