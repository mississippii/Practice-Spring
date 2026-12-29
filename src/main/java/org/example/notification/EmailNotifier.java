package org.example.notification;

import org.example.model.Enrollment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Only logs; it does not send a real email. */
@Component
public class EmailNotifier implements Notifier {

    private static final Logger log = LoggerFactory.getLogger(EmailNotifier.class);

    private final String sender;

    // The value comes from application.properties
    public EmailNotifier(@Value("${notification.email.sender}") String sender) {
        this.sender = sender;
    }

    @Override
    public void send(Enrollment enrollment) {
        log.info("Email from {}: {} joined {}", sender, enrollment.student().getName(), enrollment.course().getTitle());
    }
}
