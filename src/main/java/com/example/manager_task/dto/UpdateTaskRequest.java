package com.example.manager_task.dto;

import com.example.manager_task.model.TaskStatus;

public record UpdateTaskRequest(
        String title,
        String description
) {
}
