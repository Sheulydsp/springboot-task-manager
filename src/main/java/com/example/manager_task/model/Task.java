package com.example.manager_task.model;

public record Task (

        Long id,
        String title,
        String description,
        TaskStatus status
){
}
