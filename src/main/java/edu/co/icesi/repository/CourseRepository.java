package edu.co.icesi.repository;

import edu.co.icesi.model.Course;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

@Repository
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

    @PostConstruct
    private void initialize() {
        Course a = new Course();
        a.setId(1);
        a.setName("Computación en internet II");
        a.setSchedule("MA JU 2PM a 4PM");
        a.setProfessorName("Kevin Rodriguez");
        courses.put(a.getId(), a);

        Course b = new Course();
        b.setId(2);
        b.setName("Estructuras Discretas III");
        b.setSchedule("MA JU 4PM a 6PM");
        b.setProfessorName("Juan Marcos Caidedo");
        courses.put(b.getId(), b);
    }
}
