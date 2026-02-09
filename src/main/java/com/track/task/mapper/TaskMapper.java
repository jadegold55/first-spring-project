package com.track.task.mapper;

import com.track.task.domain.CreateTaskRequest;
import com.track.task.domain.UpdateTaskRequest;
import com.track.task.domain.dto.CreateTaskRequestDto;
import com.track.task.domain.dto.TaskDto;
import com.track.task.domain.dto.UpdateTaskRequestDto;
import com.track.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);

    TaskDto toDto(Task task);

}
