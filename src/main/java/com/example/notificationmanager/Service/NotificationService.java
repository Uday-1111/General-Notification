package com.example.notificationmanager.Service;

import com.example.notificationmanager.dto.Request.NotificationRequestDto;

public interface NotificationService {
   String create(NotificationRequestDto request);
}
