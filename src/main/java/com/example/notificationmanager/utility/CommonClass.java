package com.example.notificationmanager.utility;

import com.example.notificationmanager.dto.Response.GeneralResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class CommonClass {

    public static  <T>ResponseEntity<Object> handleGenericSuccess(HttpStatus status ,T details){
        GeneralResponse<T , Object> response =
                GeneralResponse.<T, Object>builder().success(true).data(details).build();
        return  ResponseEntity.status(status).body(response);
    }

    public static <T> ResponseEntity<Object> handleGenericFailure(HttpStatus status , T errorDetails){
        GeneralResponse<T , Object> response =
                GeneralResponse.<T ,Object>builder().success(false).errorDetails(errorDetails).build();
        return ResponseEntity.status(status).body(response);
    }
}
