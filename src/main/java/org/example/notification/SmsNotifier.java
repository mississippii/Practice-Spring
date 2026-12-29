package org.example.notification;

import org.example.model.Enrollment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Only logs; it does not send a real SMS. */
@Component
public class SmsNotifier implements Notifier {

    private static final Logger log = LoggerFactory.getLogger(SmsNotifier.class);

    @Override
    public void send(Enrollment enrollment) {
        log.info("SMS: {} joined {}", enrollment.student().getName(), enrollment.course().getTitle());
    }
}
