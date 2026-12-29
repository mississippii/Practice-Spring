package org.example.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.model.Student;
import org.example.repository.CourseRepository;
import org.example.repository.EnrollmentRepository;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.Test;

/** Unit test: no Spring needed, because constructor injection lets us pass everything in. */
class EnrollmentServiceTest {

    private final Student tanvir = new Student(5, "Tanvir");
    private final Student naima = new Student(3, "Naima");
    private final Course java = course("Java", 1);
    private final Course spring = course("Spring Core", 2);
    private final List<Enrollment> sent = new ArrayList<>();
    private final Clock fixedClock = Clock.fixed(Instant.parse("2026-01-15T10:00:00Z"), ZoneOffset.UTC);
    private final EnrollmentService service = new EnrollmentService(
            new StudentRepository(List.of(tanvir, naima)), new CourseRepository(List.of(java, spring)),
            new EnrollmentRepository(), List.of(sent::add), fixedClock);

    private static Course course(String title, int capacity) {
        Course course = new Course();
        course.setTitle(title);
        course.setCapacity(capacity);
        return course;
    }

    @Test
    void savesAndNotifies() {
        Enrollment result = service.enroll(5, "Java");

        assertEquals(new Enrollment(tanvir, java, LocalDate.of(2026, 1, 15)), result);
        assertEquals(List.of(result), service.findAll());
        assertEquals(List.of(result), sent);
        assertEquals(Set.of("Java"), tanvir.getCourses());
        assertEquals(0, java.getSeatsLeft());
    }

    @Test
    void rejectsUnknownStudentOrCourse() {
        assertThrows(IllegalArgumentException.class, () -> service.enroll(99, "Java"));
        assertThrows(IllegalArgumentException.class, () -> service.enroll(5, "Cooking"));
    }

    @Test
    void rejectsDuplicateEnrollment() {
        service.enroll(5, "Spring Core");

        assertThrows(IllegalStateException.class, () -> service.enroll(5, "Spring Core"));
        assertEquals(1, sent.size());
    }

    @Test
    void rejectsFullCourse() {
        service.enroll(5, "Java");

        assertThrows(IllegalStateException.class, () -> service.enroll(3, "Java"));
        assertEquals(Set.of(), naima.getCourses());
    }

    @Test
    void rejectsStudentOverTheirLimit() {
        naima.setMaxCourses(1);
        service.enroll(3, "Spring Core");

        assertThrows(IllegalStateException.class, () -> service.enroll(3, "Java"));
        assertEquals(1, java.getSeatsLeft());
        assertEquals(1, service.findAll().size());
    }
}
