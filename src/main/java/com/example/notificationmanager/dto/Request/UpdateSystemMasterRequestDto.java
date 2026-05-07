package com.example.notificationmanager.dto.Request;

import com.example.notificationmanager.Enum.Status;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSystemMasterRequestDto {

    @NotNull
    private String existName;

    @NotNull
    private String newName;

    @NotNull
    private Status status;
}
