package com.hf.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {

    @Id
    private String id;

    private String name;
    private String email;
    private String phone;

    private int currentStreak;
    private int bestStreak;

    private String friendId;

    @Column(nullable = false)
    private LocalDate lastActiveDate;

    @Column(nullable = false)
    private int totalTasksToday;

    @Column(nullable = false)
    private int completedTasksToday;

    public User() {
        this.lastActiveDate = LocalDate.now();
        this.totalTasksToday = 0;
        this.completedTasksToday = 0;
    }

    // getters and setters (all fields)

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getCurrentStreak() { return currentStreak; }
    public void setCurrentStreak(int currentStreak) { this.currentStreak = currentStreak; }

    public int getBestStreak() { return bestStreak; }
    public void setBestStreak(int bestStreak) { this.bestStreak = bestStreak; }

    public String getFriendId() { return friendId; }
    public void setFriendId(String friendId) { this.friendId = friendId; }

    public LocalDate getLastActiveDate() { return lastActiveDate; }
    public void setLastActiveDate(LocalDate lastActiveDate) { this.lastActiveDate = lastActiveDate; }

    public int getTotalTasksToday() { return totalTasksToday; }
    public void setTotalTasksToday(int totalTasksToday) { this.totalTasksToday = totalTasksToday; }

    public int getCompletedTasksToday() { return completedTasksToday; }
    public void setCompletedTasksToday(int completedTasksToday) { this.completedTasksToday = completedTasksToday; }
}