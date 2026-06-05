package com.example.manager_task.exception;

public class TaskNotFoundException  extends RuntimeException{

    public TaskNotFoundException(
            String message) {

        super(message);
    }
}
