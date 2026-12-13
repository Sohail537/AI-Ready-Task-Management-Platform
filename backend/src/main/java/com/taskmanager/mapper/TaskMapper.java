package com.taskmanager.mapper;

import com.taskmanager.dto.request.TaskRequestDto;
import com.taskmanager.dto.response.TaskResponseDto;
import com.taskmanager.entity.Task;

public class TaskMapper {

    public static Task toEntity(TaskRequestDto request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        return task;
    }

    public static TaskResponseDto toResponseDto(Task task) {

        TaskResponseDto response = new TaskResponseDto();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());

        response.setUserId(
            task.getUser() == null ? null : task.getUser().getId()
        );

        return response;
    }
}