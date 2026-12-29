package org.example.model;

import java.util.LinkedHashSet;
import java.util.Set;

/** A class, not a record: it has rules, and its list of courses changes over time. */
public class Student {

    private final int roll;
    private final String name;
    private int maxCourses = 3;
    private final Set<String> courses = new LinkedHashSet<>();

    // Called by <constructor-arg>
    public Student(int roll, String name) {
        if (roll <= 0) {
            throw new IllegalArgumentException("Roll must be positive");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.roll = roll;
        this.name = name;
    }

    // Called by <property name="maxCourses">
    public void setMaxCourses(int maxCourses) {
        if (maxCourses < 1) {
            throw new IllegalArgumentException("maxCourses must be at least 1");
        }
        this.maxCourses = maxCourses;
    }

    // Package-private: only Course calls this, so both sides stay in step
    void joinCourse(String title) {
        if (courses.size() >= maxCourses) {
            throw new IllegalStateException(name + " has reached the limit of " + maxCourses + " course(s)");
        }
        courses.add(title);
    }

    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    public Set<String> getCourses() {
        return Set.copyOf(courses);
    }
}
