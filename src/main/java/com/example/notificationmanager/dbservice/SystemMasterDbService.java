package com.example.notificationmanager.dbservice;

import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;

import java.util.Optional;
import java.util.UUID;

public interface SystemMasterDbService {
    SystemMaster save (SystemMaster systemMaster);
    Optional<SystemMaster> findByName(String name);
}
