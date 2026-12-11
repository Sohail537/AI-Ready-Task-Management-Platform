package com.taskmanager.dto;

import com.taskmanager.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

public class TaskStatusUpdateDto {

    @NotNull(message = "Task status is required")
    private TaskStatus status;

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}