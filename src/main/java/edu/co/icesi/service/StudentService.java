package edu.co.icesi.service;

import edu.co.icesi.model.Student;
import edu.co.icesi.repository.CourseRepository;
import edu.co.icesi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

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
