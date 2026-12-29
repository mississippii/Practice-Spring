package org.example.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.model.Student;
import org.example.notification.Notifier;
import org.example.repository.CourseRepository;
import org.example.repository.EnrollmentRepository;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final StudentRepository students;
    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;
    private final List<Notifier> notifiers;
    private final Clock clock;

    // Constructor injection. Spring fills the list with every Notifier bean.
    public EnrollmentService(StudentRepository students, CourseRepository courses,
                             EnrollmentRepository enrollments, List<Notifier> notifiers, Clock clock) {
        this.students = students;
        this.courses = courses;
        this.enrollments = enrollments;
        this.notifiers = notifiers;
        this.clock = clock;
    }

    public Enrollment enroll(int roll, String courseTitle) {
        Student student = students.findByRoll(roll)
                .orElseThrow(() -> new IllegalArgumentException("No student with roll " + roll));
        Course course = courses.findByTitle(courseTitle)
                .orElseThrow(() -> new IllegalArgumentException("No course called " + courseTitle));

        course.addStudent(student);   // checks seats, duplicates and the student's limit
        Enrollment enrollment = new Enrollment(student, course, LocalDate.now(clock));
        enrollments.save(enrollment);
        notifiers.forEach(notifier -> notifier.send(enrollment));
        return enrollment;
    }

    public List<Enrollment> findAll() {
        return enrollments.findAll();
    }
}
