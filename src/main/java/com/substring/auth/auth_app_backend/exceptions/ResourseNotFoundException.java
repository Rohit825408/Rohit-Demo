package com.substring.auth.auth_app_backend.exceptions;

public class ResourseNotFoundException extends RuntimeException{
    public ResourseNotFoundException(String message){
        super(message);
    }
    public ResourseNotFoundException(){
        super("Resourse not found");
    }
}
