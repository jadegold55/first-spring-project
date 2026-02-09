package com.track.task.service;

import com.track.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

import com.track.task.domain.CreateTaskRequest;
import com.track.task.domain.UpdateTaskRequest;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    List<Task> getAllTasks();

    Task getTask(UUID id);

    Task updateTask(UUID id, UpdateTaskRequest request);

    void deleteTask(UUID id);

}
