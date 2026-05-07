package com.example.notificationmanager.dto.Request;

import com.example.notificationmanager.Enum.Status;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubNotificationRequestDto {

    @NotNull
    private UUID notificationId;
    @NotNull
    private String name;
    @NotNull
    private  String purpose;
    @NotNull
    private String title;
    @NotNull
    private  String displayMessage;

    private Boolean hasButton;

    private String imageUrl;

    private Boolean hasImage;


    private Status status;


}
