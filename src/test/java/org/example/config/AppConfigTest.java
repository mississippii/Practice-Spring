package org.example.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;

import org.example.model.Course;
import org.example.model.Student;
import org.example.notification.Notifier;
import org.example.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

/** Integration test: starts the real container and checks that the beans connect. */
@SpringJUnitConfig(AppConfig.class)
class AppConfigTest {

    @Autowired
    private EnrollmentService service;

    @Autowired
    private List<Notifier> notifiers;

    @Autowired
    @Qualifier("st1")
    private Student tanvir;

    @Autowired
    @Qualifier("springCourse")
    private Course springCourse;

    @Test
    void containerConnectsTheBeans() {
        assertEquals(2, notifiers.size());
        assertEquals("Naima", service.enroll(3, "Java").student().getName());
        assertSame(tanvir, springCourse.getLeader());   // XML ref gives the same object
    }
}
