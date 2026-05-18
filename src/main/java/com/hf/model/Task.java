package com.hf.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Task {

    @Id
    private String id;

    private String userId;

    private String title;
    private String description;

    private LocalDate taskDate;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    private String failureReason;

    // 🔥 Better tracking
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 🔥 Notification tracking (extendable later)
    private boolean morningNotified;
    private boolean nightNotified;
    private boolean smsNotified;
    private boolean emailNotified;

    public Task() {
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getTaskDate() {
        return taskDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public boolean isMorningNotified() {
        return morningNotified;
    }

    public boolean isNightNotified() {
        return nightNotified;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTaskDate(LocalDate taskDate) {
        this.taskDate = taskDate;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public void setMorningNotified(boolean morningNotified) {
        this.morningNotified = morningNotified;
    }

    public void setNightNotified(boolean nightNotified) {
        this.nightNotified = nightNotified;
    }
}
