package com.nailstudio.api.scheduler;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@EnableScheduling
@Service
public class HoldSweeper {
    @Scheduled(fixedDelay = 60000)
    public void releaseExpired() {
    //    ...
    }
}