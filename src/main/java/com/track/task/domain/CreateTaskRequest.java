package com.track.task.domain;

import java.time.LocalDate;
import com.track.task.domain.entity.TaskPriority;

public record CreateTaskRequest(String title, String description, LocalDate dueDate, TaskPriority priority) {

}
