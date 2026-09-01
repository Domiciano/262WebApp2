package edu.co.icesi.service;

import edu.co.icesi.model.Student;
import edu.co.icesi.repository.ICourseRepository;
import edu.co.icesi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ICourseRepository courseRepository;


    public void addStudent(Student student) {
        //Solo puedo registrar al estudiante si el curso existe
        if( courseRepository.existById(student.getCourseId()) ) {
            studentRepository.save(student);
            System.out.println("Student saved");
        }else{
            System.out.println("Course not found");
        }


    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }
}
