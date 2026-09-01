package edu.co.icesi.service;

import edu.co.icesi.model.Course;
import edu.co.icesi.repository.ICourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private ICourseRepository courseRepository;

    public void addCourse(Course course) {
        courseRepository.save(course);
    }

    public Collection<Course> getCourses() {
        return courseRepository.findAll();
    }
}
