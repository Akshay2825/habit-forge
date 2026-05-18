package com.hf.service;

import com.hf.model.Task;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getTasksByUser(String userId);

    List<Task> getTasksByUserAndDate(String userId, LocalDate date);

    Task updateStatus(String taskId, String status);

    void deleteTask(String taskId);
}