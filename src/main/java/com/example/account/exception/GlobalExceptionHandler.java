package com.example.account.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.account.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ErrorResponse handleAccountNotFoundException(AccountNotFoundException ex) {
        return new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            "NOT_FOUND",
            ex.getMessage(),
            java.time.LocalDateTime.now()
        );
    }
    
    @ExceptionHandler(InvalidAccountStateException.class)
    public ErrorResponse handleInvalidAccountStateException(InvalidAccountStateException ex) {
        return new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            "INVALID_ACCOUNT_STATE",
            ex.getMessage(),
            java.time.LocalDateTime.now()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleValidationException(MethodArgumentNotValidException ex) {
        return new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            "VALIDATION_ERROR",
            ex.getBindingResult().getAllErrors().get(0).getDefaultMessage(),
            java.time.LocalDateTime.now()
        );
    }

    @ExceptionHandler(Exception.class)
    public ErrorResponse handleGenericException(Exception ex) {
        return new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "INTERNAL_SERVER_ERROR",
            "An unexpected error occurred.",
            java.time.LocalDateTime.now()
        );
    }
}