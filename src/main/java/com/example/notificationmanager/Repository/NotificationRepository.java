package com.example.notificationmanager.Repository;

import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.NotificationRequestDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    Notification save(Notification request);
    Optional<Notification> findById(UUID id);
}
