package com.hf.serviceImpl;

import com.hf.model.Task;
import com.hf.model.User;
import com.hf.repository.TaskRepository;
import com.hf.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class HabitEngineService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    /* ---------------- DAILY RESET ---------------- */
    public void resetDailyStats() {

        List<User> users = userRepository.findAll();

        for (User user : users) {

            if (user.getLastActiveDate() == null ||
                    !user.getLastActiveDate().equals(LocalDate.now())) {

                user.setTotalTasksToday(0);
                user.setCompletedTasksToday(0);
                user.setLastActiveDate(LocalDate.now());

                userRepository.save(user);
            }
        }
    }

    /* ---------------- UPDATE STREAK ---------------- */
    public void updateStreak(User user) {

        if (user.getTotalTasksToday() == 0) return;

        double ratio = (double) user.getCompletedTasksToday()
                / user.getTotalTasksToday();

        if (ratio >= 0.8) {

            user.setCurrentStreak(user.getCurrentStreak() + 1);

            if (user.getCurrentStreak() > user.getBestStreak()) {
                user.setBestStreak(user.getCurrentStreak());
            }

        } else {
            user.setCurrentStreak(0);
        }

        userRepository.save(user);
    }

    /* ---------------- FRIEND COMPARISON ---------------- */
    public String compareFriends(String userId) {

        User user = userRepository.findById(userId).orElse(null);
        if (user == null || user.getFriendId() == null) return "No friend linked";

        User friend = userRepository.findById(user.getFriendId()).orElse(null);
        if (friend == null) return "Friend not found";

        return "You: " + user.getCompletedTasksToday() + "/" + user.getTotalTasksToday()
                + " | Friend: " + friend.getCompletedTasksToday() + "/" + friend.getTotalTasksToday();
    }

    /* ---------------- UPDATE COUNTERS ---------------- */
    public void updateCountersOnTaskChange(Task task, boolean isCompleted) {

        User user = userRepository.findById(task.getUserId()).orElse(null);
        if (user == null) return;

        user.setTotalTasksToday(user.getTotalTasksToday() + 1);

        if (isCompleted) {
            user.setCompletedTasksToday(user.getCompletedTasksToday() + 1);
        }

        userRepository.save(user);
    }
}
