package com.example.notificationmanager.Service.Impl;

import com.example.notificationmanager.Exception.CustomValidationException;
import com.example.notificationmanager.Service.SubNotificationService;
import com.example.notificationmanager.dbservice.NotificationDbService;
import com.example.notificationmanager.dbservice.SubNotificationDbservice;
import com.example.notificationmanager.domain.Notification;
import com.example.notificationmanager.domain.SubNotification;
import com.example.notificationmanager.dto.Request.SubNotificationRequestDto;
import com.example.notificationmanager.dto.Request.UpdateSubNotificationDto;
import com.example.notificationmanager.dto.Response.FieldErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubNotificationServiceimpl implements SubNotificationService {
     private final SubNotificationDbservice subNotificationDbservice;
     private final NotificationDbService notificationDbService;

    @Override
    public String create(SubNotificationRequestDto requestDto) {
        Notification notificationId = notificationDbService.findById(requestDto.getNotificationId())
                .orElseThrow(()-> new CustomValidationException(
                        List.of(new FieldErrorResponse(
                                "notificationId" ,"Notification Id not found"))));

        SubNotification subNotification = new SubNotification();
        subNotification.setNotificationId(notificationId);
        subNotification.setName(requestDto.getName());
        subNotification.setPurpose(requestDto.getPurpose());
        subNotification.setTitle(requestDto.getTitle());
        subNotification.setDisplayMessage(requestDto.getDisplayMessage());
       if(requestDto.getHasButton() != null) {
           subNotification.setHasButton(true);
       }
        if(requestDto.getImageUrl() != null){
            subNotification.setImageUrl(requestDto.getImageUrl());
            subNotification.setHasImage(true);
        }

        if(requestDto.getStatus() != null) {
            subNotification.setStatus(requestDto.getStatus());
        }
        subNotificationDbservice.save(subNotification);
return subNotification.getId().toString();
    }

    @Override
    public String update(UpdateSubNotificationDto request) {
      SubNotification subNotification =  subNotificationDbservice.findByName(request.getName())
              .orElseThrow(()-> new CustomValidationException(
                      List.of(new FieldErrorResponse("name" ,"Not Found"))));
     if(request.getNotificationId() != null) {
         Notification notificationId = notificationDbService.findById(request.getNotificationId())
                 .orElseThrow(() -> new CustomValidationException(
                         List.of(new FieldErrorResponse("notificationId", "Id not found"))));
         subNotification.setNotificationId(notificationId);
     }
     subNotification.setPurpose(request.getPurpose());
     subNotification.setTitle(request.getTitle());
     subNotification.setDisplayMessage(request.getDisplayMessage());
     if(request.getHasButton() != null){
         subNotification.setHasButton(request.getHasButton());
     }
     if(request.getImageUrl() != null){
         subNotification.setImageUrl(request.getImageUrl());
         subNotification.setHasImage(true);
     }
     if(request.getStatus() != null){
         subNotification.setStatus(request.getStatus());
     }
     subNotificationDbservice.save(subNotification);
     return subNotification.getId().toString();
    }
}
