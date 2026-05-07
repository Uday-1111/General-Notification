package com.example.notificationmanager.Repository;

import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SystemMasterRepository extends JpaRepository<SystemMaster, UUID> {
SystemMaster save(SystemMaster systemMaster);

Optional<SystemMaster> findBySystemName(String name);
}
 //create update