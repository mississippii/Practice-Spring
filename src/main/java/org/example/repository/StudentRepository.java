package org.example.repository;

import java.util.List;
import java.util.Optional;

import org.example.model.Student;
import org.springframework.stereotype.Repository;

/** Holds the students from applicationContext.xml. A real project would read from a database here. */
@Repository
public class StudentRepository {

    private final List<Student> students;

    // Spring fills the list with every Student bean from the XML
    public StudentRepository(List<Student> students) {
        this.students = students;
    }

    public Optional<Student> findByRoll(int roll) {
        return students.stream().filter(s -> s.getRoll() == roll).findFirst();
    }
}
