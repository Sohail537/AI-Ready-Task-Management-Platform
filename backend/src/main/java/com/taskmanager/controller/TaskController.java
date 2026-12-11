package com.taskmanager.controller;

import com.taskmanager.dto.TaskStatusUpdateDto;
import com.taskmanager.dto.request.TaskRequestDto;
import com.taskmanager.dto.response.TaskResponseDto;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.service.TaskService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(
        @Valid @RequestBody TaskRequestDto request) {
        TaskResponseDto response = taskService.createTask(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks(@RequestParam Long userId) {
        List<TaskResponseDto> tasks = taskService.getAllTasks(userId);

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(
            @PathVariable Long id,
            @RequestParam Long userId) {
        TaskResponseDto task = taskService.getTaskById(id, userId);

        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @PathVariable Long id,
            @RequestParam Long userId,
            @Valid @RequestBody TaskRequestDto request) {

        TaskResponseDto updatedTask =
                taskService.updateTask(id, userId, request);

        return ResponseEntity.ok(updatedTask);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponseDto> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam Long userId,
            @Valid @RequestBody TaskStatusUpdateDto request) {

        TaskResponseDto updatedTask =
                taskService.updateTaskStatus(id, userId, request);

        return ResponseEntity.ok(updatedTask);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<TaskResponseDto>> filterTasks(
            @RequestParam Long userId,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority) {

        List<TaskResponseDto> tasks =
                taskService.filterTasks(userId, status, priority);

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<TaskResponseDto>> getTasksWithPagination(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page must be non-negative and size must be between 1 and 100"
            );
        }

        if (!List.of("createdAt", "updatedAt", "title", "dueDate")
                .contains(sortBy)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unsupported sort field"
            );
        }

        Sort.Direction sortDirection;
        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Direction must be asc or desc"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        Page<TaskResponseDto> tasks =
                taskService.getTasksWithPagination(
                        userId, status, priority, pageable
                );

        return ResponseEntity.ok(tasks);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            @RequestParam Long userId) {

        taskService.deleteTask(id, userId);

        return ResponseEntity.noContent().build();
    }
}