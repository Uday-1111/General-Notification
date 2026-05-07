package com.example.notificationmanager.dbservice.Impl;

import com.example.notificationmanager.Repository.SubNotificationRepository;
import com.example.notificationmanager.dbservice.SubNotificationDbservice;
import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubNotificationDbServiceImpl implements SubNotificationDbservice {
    private final SubNotificationRepository subNotificationRepository;

    @Override
    public SubNotification save(SubNotification request) {
        return subNotificationRepository.save(request);
    }

    @Override
    public Optional<SubNotification> findByName(String name) {
        return subNotificationRepository.findByName(name);
    }
}
