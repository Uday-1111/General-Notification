package com.example.notificationmanager.Service.Impl;

import com.example.notificationmanager.Enum.Status;
import com.example.notificationmanager.Exception.CustomValidationException;
import com.example.notificationmanager.Service.SystemMasterService;
import com.example.notificationmanager.dbservice.SystemMasterDbService;
import com.example.notificationmanager.domain.SystemMaster;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSystemMasterRequestDto;
import com.example.notificationmanager.dto.Response.FieldErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SystemMasterServiceImpl implements SystemMasterService {

    private final SystemMasterDbService systemMasterDbService;
    @Override
    public String save(SystemMasterRequestDto system) {
        SystemMaster systemMaster = new SystemMaster();
        systemMaster.setSystemName(system.getName());
        systemMaster.setStatus(system.getStatus() != null ? system.getStatus() : Status.DEACTIVATE);
         systemMasterDbService.save(systemMaster);
         return systemMaster.getId().toString();
    }

    @Override
    public void update(UpdateSystemMasterRequestDto updateSystem) {
        SystemMaster systemMaster = systemMasterDbService.findByName(updateSystem.getExistName())
                        .orElseThrow( ()-> new CustomValidationException(List.of(new FieldErrorResponse("system_name" ,"Not found"))));
        systemMaster.setSystemName(updateSystem.getNewName());
        systemMaster.setStatus(updateSystem.getStatus());
        systemMasterDbService.save(systemMaster);
    }
}
