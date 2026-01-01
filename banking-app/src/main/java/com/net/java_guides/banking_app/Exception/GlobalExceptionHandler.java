package com.net.java_guides.banking_app.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    //Handled Specific Exception - Account Exception
@ExceptionHandler(AccountException.class)
    public ResponseEntity<ErrorDetails> handledAccountException(AccountException exception, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "ACCOUNT_NOT_FOUND"
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }
    // Handle Generic Exception - if we get Any Exception Instead of AccountException Then It hand,led by this generic exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handledGenericException(Exception exception, WebRequest webRequest){
    ErrorDetails errorDetails= new ErrorDetails(
            LocalDateTime.now(),
            exception.getMessage(),
            webRequest.getDescription(false),
            "INTERNAL_SERVER_ERROR"
    );
    return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
    }



}
