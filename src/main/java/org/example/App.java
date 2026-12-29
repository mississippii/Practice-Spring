package org.example;

import org.example.config.AppConfig;
import org.example.service.EnrollmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            EnrollmentService service = context.getBean(EnrollmentService.class);

            service.enroll(5, "Spring Core");
            service.enroll(3, "Java");

            service.findAll().forEach(e ->
                    log.info("Saved: {} -> {} on {}", e.student().getName(), e.course().getTitle(), e.date()));
        }
    }
}
