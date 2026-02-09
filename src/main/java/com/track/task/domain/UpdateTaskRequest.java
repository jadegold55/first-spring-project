package com.track.task.domain;

import java.time.LocalDate;

import com.track.task.domain.entity.TaskPriority;
import com.track.task.domain.entity.TaskStatus;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status) {
}
