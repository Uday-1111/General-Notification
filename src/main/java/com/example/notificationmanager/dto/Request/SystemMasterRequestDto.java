package com.example.notificationmanager.dto.Request;

import com.example.notificationmanager.Enum.Status;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SystemMasterRequestDto {
    @NotNull
    private String name;

private Status status;
}
