package com.example.notificationmanager.Controller;

import com.example.notificationmanager.Service.SubNotificationService;
import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSubNotificationDto;
import com.example.notificationmanager.utility.CommonClass;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SubNotificationController {

    private final SubNotificationService subNotificationService;

    @PostMapping("/add-sub-notification")
    public ResponseEntity<Object> create(@RequestBody SubNotificationRequestDto request){
        return CommonClass.handleGenericSuccess(HttpStatus.OK ,subNotificationService.create(request));
    }

    @PostMapping("/update-sub-notification")
    public ResponseEntity<Object> update(@RequestBody UpdateSubNotificationDto request){
        return CommonClass.handleGenericSuccess(HttpStatus.OK,subNotificationService.update(request));
    }
}
