package edu.co.icesi.config;


import edu.co.icesi.repository.CourseRepository;
import edu.co.icesi.repository.StudentRepository;
import edu.co.icesi.service.CourseService;
import edu.co.icesi.service.StudentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ContextConfig {

    //Repositories
    @Bean(initMethod = "initialize")
    public CourseRepository courseRepository(){
        return new CourseRepository();
    }

    @Bean
    public StudentRepository studentRepository(CourseRepository courseRepository){
        return new StudentRepository(courseRepository);
    }

    //Services
    @Bean
    public CourseService courseService(CourseRepository courseRepository){
        return new CourseService(courseRepository);
    }

    @Bean
    public StudentService studentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository
    ){
        return new StudentService(studentRepository, courseRepository);
    }

}
