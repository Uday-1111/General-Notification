package com.example.notificationmanager.dto.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.sql.Timestamp;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GeneralResponse<T , R>{

@Builder.Default
    private Boolean success = true;
    private String message;
    private String code;
    private T errorDetails;
    private R data;

    @Builder.Default
    private Timestamp  timestamp = new Timestamp(System.currentTimeMillis());

}
