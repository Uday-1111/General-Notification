package com.example.notificationmanager.Repository;

import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SubNotificationRepository extends JpaRepository<SubNotification , UUID> {
SubNotification save(SubNotification notification);
Optional<SubNotification> findByName(String name);
}
