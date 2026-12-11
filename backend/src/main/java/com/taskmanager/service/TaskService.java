
package com.taskmanager.service;

import com.taskmanager.dto.TaskStatusUpdateDto;
import com.taskmanager.dto.request.TaskRequestDto;
import com.taskmanager.dto.response.TaskResponseDto;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.TaskMapper;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Validated
public class TaskService {

        private final TaskRepository taskRepository;
        private final UserRepository userRepository;

        public TaskService(
                        TaskRepository taskRepository,
                        UserRepository userRepository) {

                this.taskRepository = taskRepository;
                this.userRepository = userRepository;
        }

        public TaskResponseDto createTask(TaskRequestDto request) {
                User user = userRepository.findById(request.getUserId())
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "User not found with id: " + request.getUserId()));

                Task task = TaskMapper.toEntity(request);
                task.setUser(user);

                Task savedTask = taskRepository.save(task);

                return TaskMapper.toResponseDto(savedTask);
        }

        public List<TaskResponseDto> getAllTasks(Long userId) {
                List<Task> tasks = taskRepository.findAllByUser_Id(userId);

                return tasks.stream()
                                .map(TaskMapper::toResponseDto)
                                .toList();
        }

        public TaskResponseDto getTaskById(Long id, Long userId) {
                Task task = taskRepository.findByIdAndUser_Id(id, userId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Task not found with id: " + id));

                return TaskMapper.toResponseDto(task);
        }

        public TaskResponseDto updateTask(
                        Long id,
                        Long userId,
                        TaskRequestDto request) {

                Task existingTask = taskRepository
                                .findByIdAndUser_Id(id, userId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Task not found with id: " + id));

                existingTask.setTitle(request.getTitle());
                existingTask.setDescription(request.getDescription());
                existingTask.setPriority(request.getPriority());
                existingTask.setDueDate(request.getDueDate());

                Task updatedTask = taskRepository.save(existingTask);

                return TaskMapper.toResponseDto(updatedTask);
        }

        public TaskResponseDto updateTaskStatus(
                        Long id,
                        Long userId,
                        TaskStatusUpdateDto request) {

                Task task = taskRepository.findByIdAndUser_Id(id, userId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Task not found with id: " + id));

                task.setStatus(request.getStatus());
                Task updatedTask = taskRepository.save(task);

                return TaskMapper.toResponseDto(updatedTask);
        }

        public List<TaskResponseDto> filterTasks(
                        Long userId,
                        TaskStatus status,
                        TaskPriority priority) {

                List<Task> tasks;

                if (status != null && priority != null) {
                        tasks = taskRepository.findAllByUser_IdAndStatusAndPriority(userId, status, priority);
                } else if (status != null) {
                        tasks = taskRepository.findAllByUser_IdAndStatus(userId, status);
                } else if (priority != null) {
                        tasks = taskRepository.findAllByUser_IdAndPriority(userId, priority);
                } else {
                        tasks = taskRepository.findAll();
                }

                return tasks.stream()
                                .map(TaskMapper::toResponseDto)
                                .collect(Collectors.toList());
        }

        public Page<TaskResponseDto> getTasksWithPagination(
                        Long userId,
                        TaskStatus status,
                        TaskPriority priority,
                        Pageable pageable) {

                Page<Task> taskPage;

                if (status != null && priority != null) {
                        taskPage = taskRepository.findAllByUser_IdAndStatusAndPriority(userId, status, priority,
                                        pageable);
                } else if (status != null) {
                        taskPage = taskRepository.findAllByUser_IdAndStatus(userId, status, pageable);
                } else if (priority != null) {
                        taskPage = taskRepository.findAllByUser_IdAndPriority(userId, priority, pageable);
                } else {
                        taskPage = taskRepository.findAll(pageable);
                }

                return taskPage.map(TaskMapper::toResponseDto);
        }

        public void deleteTask(Long id, Long userId) {
                Task task = taskRepository.findByIdAndUser_Id(id, userId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                                "Task not found with id: " + id));

                taskRepository.delete(task);
        }
}