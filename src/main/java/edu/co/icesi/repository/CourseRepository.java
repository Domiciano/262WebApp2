package edu.co.icesi.repository;

import edu.co.icesi.model.Course;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class CourseRepository {
    private HashMap<Integer, Course> courses;

    public CourseRepository() {
        courses = new HashMap<>();
    }

    public Collection<Course> findAll() {
        return courses.values();
    }

    public void save(Course course) {
        courses.put(course.getId(), course);
    }

    public boolean existById(int courseID) {
        return courses.containsKey(courseID);
    }
}
