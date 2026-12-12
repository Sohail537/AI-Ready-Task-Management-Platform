package com.taskmanager.service;

import com.taskmanager.dto.request.TaskRequestDto;
import com.taskmanager.dto.response.TaskResponseDto;
import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.TaskMapper;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import com.taskmanager.security.CurrentUserService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;

    public TaskService(
            TaskRepository taskRepository,
            UserRepository userRepository,
            CurrentUserService currentUserService) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
    }

    @Transactional
    public TaskResponseDto createTask(TaskRequestDto request) {

        Long userId = currentUserService.getCurrentUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Authenticated user not found"
                        )
                );

        Task task = TaskMapper.toEntity(request);
        task.setUser(user);

        Task savedTask = taskRepository.save(task);

        return TaskMapper.toResponseDto(savedTask);
    }

    public Page<TaskResponseDto> getTasks(
            TaskStatus status,
            TaskPriority priority,
            int page,
            int size,
            String sortBy,
            String sortDirection) {

        Long userId = currentUserService.getCurrentUserId();

        Sort.Direction direction =
                "desc".equalsIgnoreCase(sortDirection)
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );

        Page<Task> tasks;

        if (status != null && priority != null) {
            tasks = taskRepository.findAllByUser_IdAndStatusAndPriority(
                    userId, status, priority, pageable
            );
        } else if (status != null) {
            tasks = taskRepository.findAllByUser_IdAndStatus(
                    userId, status, pageable
            );
        } else if (priority != null) {
            tasks = taskRepository.findAllByUser_IdAndPriority(
                    userId, priority, pageable
            );
        } else {
            tasks = taskRepository.findAllByUser_Id(userId, pageable);
        }

        return tasks.map(TaskMapper::toResponseDto);
    }

    public TaskResponseDto getTaskById(Long taskId) {

        Long userId = currentUserService.getCurrentUserId();

        Task task = findTaskByIdAndUserId(taskId, userId);

        return TaskMapper.toResponseDto(task);
    }

    @Transactional
    public TaskResponseDto updateTask(
            Long taskId,
            TaskRequestDto request) {

        Long userId = currentUserService.getCurrentUserId();

        Task task = findTaskByIdAndUserId(taskId, userId);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        Task updatedTask = taskRepository.save(task);

        return TaskMapper.toResponseDto(updatedTask);
    }

    @Transactional
    public void deleteTask(Long taskId) {

        Long userId = currentUserService.getCurrentUserId();

        Task task = findTaskByIdAndUserId(taskId, userId);

        taskRepository.delete(task);
    }

    private Task findTaskByIdAndUserId(
            Long taskId,
            Long userId) {

        return taskRepository.findByIdAndUser_Id(taskId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with id: " + taskId
                        )
                );
    }
}
