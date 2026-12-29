package org.example.model;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Has a limited number of seats and tracks who has joined. */
public class Course {

    private static final Logger log = LoggerFactory.getLogger(Course.class);

    private String title;
    private int capacity;
    private Student leader;
    private final List<Student> students = new ArrayList<>();

    // Setters are called by <property>
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setLeader(Student leader) {
        this.leader = leader;
    }

    /** init-method: runs after all the setters, so every value can be checked here. */
    public void open() {
        if (title == null || title.isBlank() || capacity < 1 || leader == null) {
            throw new IllegalStateException("Course needs a title, a capacity and a leader");
        }
        log.info("Opened {}: {} seat(s), leader {}", title, capacity, leader.getName());
    }

    /** destroy-method: runs when the container closes. */
    public void close() {
        log.info("Closed {} with {} student(s)", title, students.size());
    }

    public void addStudent(Student student) {
        if (students.contains(student)) {
            throw new IllegalStateException(student.getName() + " is already enrolled in " + title);
        }
        if (getSeatsLeft() == 0) {
            throw new IllegalStateException(title + " is full");
        }
        student.joinCourse(title);
        students.add(student);
    }

    public int getSeatsLeft() {
        return capacity - students.size();
    }

    public String getTitle() {
        return title;
    }

    public Student getLeader() {
        return leader;
    }
}
