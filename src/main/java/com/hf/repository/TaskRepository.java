package com.hf.repository;

import com.hf.model.Task;
import com.hf.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, String> {

    List<Task> findByUserId(String userId);

    List<Task> findByUserIdAndTaskDate(String userId, LocalDate taskDate);

    List<Task> findByTaskDateAndStatus(LocalDate taskDate, TaskStatus status);
}