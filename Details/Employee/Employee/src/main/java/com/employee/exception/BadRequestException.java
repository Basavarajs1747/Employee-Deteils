package com.employee.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends RuntimeException{

    private  String message;
    private  HttpStatus status;



    public BadRequestException(String message) {
//        super(message);
        this.status = HttpStatus.BAD_REQUEST;
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }


}
