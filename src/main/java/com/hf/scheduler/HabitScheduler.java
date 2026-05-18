package com.hf.scheduler;

import com.hf.serviceImpl.HabitEngineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class HabitScheduler {

    @Autowired
    private HabitEngineService service;

    /* 🔥 Runs every night 11 PM */
    @Scheduled(cron = "0 0 23 * * *")
    public void nightProcess() {

        service.resetDailyStats();

        // future: email + SMS reminders here
        System.out.println("Night reset + reminders executed");
    }
}
