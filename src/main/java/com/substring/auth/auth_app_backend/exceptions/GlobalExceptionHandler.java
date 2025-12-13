package com.substring.auth.auth_app_backend.exceptions;
import com.substring.auth.auth_app_backend.dtos.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class GlobalExceptionHandler {
    //resourse not found exception handler :: method
    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<ErrorResponse>handleResponseNotFoundException(ResourseNotFoundException exception){
        ErrorResponse InternalServerError = new ErrorResponse(exception.getMessage(), HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(InternalServerError);

    }
}
