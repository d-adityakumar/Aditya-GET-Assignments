package service;

import java.time.Duration;
import java.time.LocalDateTime;

public class ReminderScheduler {
    public void waitUntil(LocalDateTime target) throws InterruptedException {
        long millis;
        // short sleeps keep it accurate if the computer sleeps or the clock changes
        while ((millis = Duration.between(LocalDateTime.now(), target).toMillis()) > 0) {
            Thread.sleep(Math.min(millis, 1000));
        }
    }
}