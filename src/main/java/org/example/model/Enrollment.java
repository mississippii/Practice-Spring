package org.example.model;

import java.time.LocalDate;

/** Never changes after it is created and has no rules, so a record fits. */
public record Enrollment(Student student, Course course, LocalDate date) {
}
