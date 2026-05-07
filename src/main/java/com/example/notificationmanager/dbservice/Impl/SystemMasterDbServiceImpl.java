package com.example.notificationmanager.dbservice.Impl;

import com.example.notificationmanager.Repository.SystemMasterRepository;
import com.example.notificationmanager.dbservice.SystemMasterDbService;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SystemMasterDbServiceImpl implements SystemMasterDbService{
    private final SystemMasterRepository systemMasterRepository;
    @Override
    public SystemMaster save(SystemMaster systemMaster) {
        return systemMasterRepository.save(systemMaster);
    }

    @Override
    public Optional<SystemMaster> findByName(String name) {
        return systemMasterRepository.findBySystemName(name);
    }
}
