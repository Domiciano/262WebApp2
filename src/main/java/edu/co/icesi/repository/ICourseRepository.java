package edu.co.icesi.repository;


import edu.co.icesi.model.Course;

import java.util.Collection;

//Aqui pongo el contrato de la clase
public interface ICourseRepository {

    Collection<Course> findAll();
    void save(Course course);
    boolean existById(int courseID);

}
