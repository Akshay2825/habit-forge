package com.hf.service;

import com.hf.model.User;

public interface StreakService {

    void updateStreak(User user, boolean completedToday);
}
