package com.taskmanager.repository;

import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Find tasks belonging to a user
    List<Task> findAllByUser_Id(Long userId);

    // Find a particular task belonging to a user
    Optional<Task> findByIdAndUser_Id(Long id, Long userId);

    // Filter by user and status
    List<Task> findAllByUser_IdAndStatus(
            Long userId,
            TaskStatus status
    );

    // Filter by user and priority
    List<Task> findAllByUser_IdAndPriority(
            Long userId,
            TaskPriority priority
    );

    // Filter by user, status and priority
    List<Task> findAllByUser_IdAndStatusAndPriority(
            Long userId,
            TaskStatus status,
            TaskPriority priority
    );

    // Pagination by user
    Page<Task> findAllByUser_Id(
            Long userId,
            Pageable pageable
    );

    // Pagination with status
    Page<Task> findAllByUser_IdAndStatus(
            Long userId,
            TaskStatus status,
            Pageable pageable
    );

    // Pagination with priority
    Page<Task> findAllByUser_IdAndPriority(
            Long userId,
            TaskPriority priority,
            Pageable pageable
    );

    // Pagination with status and priority
    Page<Task> findAllByUser_IdAndStatusAndPriority(
            Long userId,
            TaskStatus status,
            TaskPriority priority,
            Pageable pageable
    );
}