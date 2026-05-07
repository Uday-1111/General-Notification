package com.example.notificationmanager.Controller;

import com.example.notificationmanager.Service.SystemMasterService;
import com.example.notificationmanager.dto.Request.SystemMasterRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSystemMasterRequestDto;
import com.example.notificationmanager.utility.CommonClass;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SystemMasterController {
private final SystemMasterService systemMasterService;

@PostMapping("/add-system")
    public ResponseEntity<Object> addSystem(@RequestBody  SystemMasterRequestDto systemMasterRequestDto){
     return CommonClass.handleGenericSuccess(HttpStatus.OK , systemMasterService.save(systemMasterRequestDto));
}

@PostMapping("/update-system")
    public ResponseEntity<Object> updateSystem(@RequestBody UpdateSystemMasterRequestDto update){
    systemMasterService.update(update);
    return CommonClass.handleGenericSuccess(HttpStatus.OK , "updated Successfully");
}
}
