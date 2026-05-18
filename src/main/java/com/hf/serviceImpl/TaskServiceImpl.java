package com.hf.serviceImpl;

import com.hf.model.Task;
import com.hf.model.TaskStatus;
import com.hf.repository.TaskRepository;
import com.hf.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(Task task) {
        task.setStatus(TaskStatus.PENDING);
        task.setTaskDate(LocalDate.now());
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getTasksByUser(String userId) {
        return taskRepository.findByUserId(userId);
    }

    @Override
    public List<Task> getTasksByUserAndDate(String userId, LocalDate date) {
        return taskRepository.findByUserIdAndTaskDate(userId, date);
    }

    @Override
    public Task updateStatus(String taskId, String status) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(TaskStatus.valueOf(status));
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(String taskId) {
        taskRepository.deleteById(taskId);
    }
}