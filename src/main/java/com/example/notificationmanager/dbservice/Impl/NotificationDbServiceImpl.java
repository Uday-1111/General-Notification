package com.example.notificationmanager.dbservice.Impl;

import com.example.notificationmanager.Repository.NotificationRepository;
import com.example.notificationmanager.dbservice.NotificationDbService;
import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.NotificationRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationDbServiceImpl implements NotificationDbService {
    private final NotificationRepository notificationRepository;

    @Override
    public Notification save(Notification request) {
        return notificationRepository.save(request);
    }
    @Override
   public Optional<Notification> findById(UUID id){
        return notificationRepository.findById(id);

    }
}
