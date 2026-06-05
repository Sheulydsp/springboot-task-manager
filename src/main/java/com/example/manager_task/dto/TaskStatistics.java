package com.example.manager_task.dto;

public record TaskStatistics(
    long total,
    long todo,
    long inProgress,
    long done )
{}
