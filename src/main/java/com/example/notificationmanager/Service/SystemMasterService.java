package com.example.notificationmanager.Service;

import com.example.notificationmanager.Repository.SystemMasterRepository;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSystemMasterRequestDto;

public interface SystemMasterService {
    String save(SystemMasterRequestDto system);
    void update(UpdateSystemMasterRequestDto updateSystem);
}
