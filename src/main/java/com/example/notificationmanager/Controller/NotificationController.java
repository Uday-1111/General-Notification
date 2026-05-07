package com.example.notificationmanager.Controller;

import com.example.notificationmanager.Service.NotificationService;
import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.dto.Request.NotificationRequestDto;
import com.example.notificationmanager.utility.CommonClass;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/add-notification")
    public ResponseEntity<Object> addNotification(@RequestBody NotificationRequestDto request){
      String id =  notificationService.create(request);
      return   CommonClass.handleGenericSuccess(HttpStatus.OK ,  id);
    }

}
