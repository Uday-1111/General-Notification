package com.example.notificationmanager.dto.Request;

import com.example.notificationmanager.Enum.Status;
import com.example.notificationmanager.Enum.NotificationType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRequestDto {
    @NotNull
    private NotificationType type;

    private Status status;
}
