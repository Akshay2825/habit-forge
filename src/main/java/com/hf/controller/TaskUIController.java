package com.hf.controller;

import com.hf.model.Task;
import com.hf.model.TaskStatus;
import com.hf.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/task")
public class TaskUIController {

    private final TaskRepository taskRepository;

    public TaskUIController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping("/add")
    public Task add(@RequestBody Task task) {

        task.setId(UUID.randomUUID().toString());
        task.setStatus(TaskStatus.PENDING);
        task.setTaskDate(LocalDate.now());

        return taskRepository.save(task);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable String id,
                         @RequestParam String status) {

        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(TaskStatus.valueOf(status));

        taskRepository.save(task);
        return "updated";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {

        taskRepository.deleteById(id);
        return "deleted";
    }
}