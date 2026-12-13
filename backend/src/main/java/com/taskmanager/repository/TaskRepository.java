
package com.taskmanager.repository;

import com.taskmanager.entity.Task;
import com.taskmanager.enums.TaskPriority;
import com.taskmanager.enums.TaskStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findAllByUser_Id(Long userId, Pageable pageable);

    Optional<Task> findByIdAndUser_Id(Long id, Long userId);

    Page<Task> findAllByUser_IdAndStatus(
            Long userId,
            TaskStatus status,
            Pageable pageable
    );

    Page<Task> findAllByUser_IdAndPriority(
            Long userId,
            TaskPriority priority,
            Pageable pageable
    );

    Page<Task> findAllByUser_IdAndStatusAndPriority(
            Long userId,
            TaskStatus status,
            TaskPriority priority,
            Pageable pageable
    );
}