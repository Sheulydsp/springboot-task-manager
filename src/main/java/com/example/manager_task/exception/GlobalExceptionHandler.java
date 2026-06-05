package com.example.manager_task.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException.class)
    public ErrorResponse handleTaskNotFound(
            TaskNotFoundException ex){

        return new ErrorResponse(
                ex.getMessage()
        );
    }


    @ExceptionHandler(RuntimeException.class)
    public ErrorResponse handleRuntimeException(RuntimeException ex){
         return new ErrorResponse(ex.getMessage());

    }
}