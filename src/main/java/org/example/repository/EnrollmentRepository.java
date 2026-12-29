package org.example.repository;

import java.util.ArrayList;
import java.util.List;

import org.example.model.Enrollment;
import org.springframework.stereotype.Repository;

/** Keeps data in memory and is not thread-safe. A real project would use a database here. */
@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public List<Enrollment> findAll() {
        return List.copyOf(enrollments);
    }
}
