package org.example.repository;

import java.util.List;
import java.util.Optional;

import org.example.model.Course;
import org.springframework.stereotype.Repository;

/** Holds the courses from applicationContext.xml. A real project would read from a database here. */
@Repository
public class CourseRepository {

    private final List<Course> courses;

    public CourseRepository(List<Course> courses) {
        this.courses = courses;
    }

    public Optional<Course> findByTitle(String title) {
        return courses.stream().filter(c -> c.getTitle().equals(title)).findFirst();
    }
}
