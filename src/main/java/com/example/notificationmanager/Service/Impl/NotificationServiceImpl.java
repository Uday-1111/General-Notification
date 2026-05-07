package com.example.notificationmanager.Service.Impl;

import com.example.notificationmanager.Service.NotificationService;
import com.example.notificationmanager.dbservice.NotificationDbService;
import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.dto.Request.NotificationRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationDbService notificationDbService;

    @Override
    public String create(NotificationRequestDto request) {
        Notification notification = new Notification();
        notification.setType(request.getType().name());
       if(request.getStatus() != null ){
           notification.setStatus(request.getStatus());
       }
        notificationDbService.save(notification);
       return notification.getId().toString();
    }
}
