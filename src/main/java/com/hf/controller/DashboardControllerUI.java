package com.hf.controller;

import com.hf.model.Task;
import com.hf.model.TaskStatus;
import com.hf.model.User;
import com.hf.repository.TaskRepository;
import com.hf.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class DashboardControllerUI {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public DashboardControllerUI(UserRepository userRepository,
                                 TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @GetMapping("/dashboard/{userId}")
    public String dashboard(@PathVariable String userId, Model model) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Task> tasks = taskRepository.findByUserId(userId);

        model.addAttribute("user", user);
        model.addAttribute("tasks", tasks);

        return "dashboard";
    }
}