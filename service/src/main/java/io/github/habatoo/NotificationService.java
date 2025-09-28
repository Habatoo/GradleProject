package io.github.habatoo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void sendWelcomeEmail(UserDto user) {
        log.info("Sending welcome email to: {}", user.getEmail());
        // Имитация отправки email
    }

    public void sendActivationNotification(UserDto user) {
        log.info("Sending activation notification to: {}", user.getEmail());
        // Имитация отправки уведомления
    }
}
