package com.example.notificationmanager.Exception;

import com.example.notificationmanager.dto.Response.FieldErrorResponse;
import com.example.notificationmanager.utility.CommonClass;
import com.sun.jdi.ObjectReference;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionalHandler {
    public static final String VALIDATION_ERROR = "ValidationError";

    @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Object>  methodValidationsErrors(MethodArgumentNotValidException ex) {
        List<FieldErrorResponse> errors =
                ex.getBindingResult().getFieldErrors().stream().map(error -> FieldErrorResponse.builder()
                        .field(error.getField()).message(ex.getMessage()).build()).toList();
        Map<String, List<FieldErrorResponse>> errorMap = new HashMap<>();
        errorMap.put(VALIDATION_ERROR, errors);
        return CommonClass.handleGenericFailure(HttpStatus.BAD_REQUEST, errorMap);
    }
@ExceptionHandler(ConstraintViolationException.class)
        public ResponseEntity<Object> constraintVolition (ConstraintViolationException ex){
        Map<String , String> errMap = new HashMap<>();
        errMap.put(VALIDATION_ERROR , ex.getMessage());
return  CommonClass.handleGenericFailure(HttpStatus.BAD_REQUEST , errMap);
         }

@ExceptionHandler(RuntimeException.class)
public ResponseEntity<Object> handleRunTimeException(RuntimeException error) {
    Map<String, String> errorDetails = new HashMap<>();
    errorDetails.put(VALIDATION_ERROR, error.getMessage());
    return CommonClass.handleGenericFailure(HttpStatus.BAD_REQUEST, errorDetails);
}

        @ExceptionHandler(CustomValidationException.class)
                public ResponseEntity<Object> handleCustomValidationException(CustomValidationException ex){
            Map<String , List<FieldErrorResponse>> error = new HashMap<>();
            error.put(VALIDATION_ERROR , ex.getFiledErrors());
            return CommonClass.handleGenericFailure(HttpStatus.BAD_REQUEST , error);
     }

}

