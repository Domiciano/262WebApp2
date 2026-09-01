package edu.co.icesi.repository;

import edu.co.icesi.model.Course;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

@Repository
public class CourseRepositoryMongoImpl
implements ICourseRepository {

    @Override
    public Collection<Course> findAll() {
        return List.of();
    }

    @Override
    public void save(Course course) {

    }

    @Override
    public boolean existById(int courseID) {
        return false;
    }
}
