package com.example.notificationmanager.Exception;

import com.example.notificationmanager.dto.Response.FieldErrorResponse;
import lombok.Getter;

import java.util.List;

@Getter
public class CustomValidationException extends RuntimeException {
private List<FieldErrorResponse> filedErrors;

    public CustomValidationException(List<FieldErrorResponse> filedErrors){
        this.filedErrors = filedErrors;
    }
}
