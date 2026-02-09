package com.example.Mybatis_Practice;

import com.example.Mybatis_Practice.models.Student;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.Mybatis_Practice.services.StudentService;

@SpringBootApplication
@MapperScan("com.example.Mybatis_Practice.mappers")
public class MybatisPracticeApplication {

	public static void main(String[] args) {

        SpringApplication.run(MybatisPracticeApplication.class, args);
	}

    @Bean
    public CommandLineRunner demo(StudentService studentService) {
        return (args) -> {
            Student s1 = new Student();
            s1.setName("Labib");
            s1.setBranch("CSE");
            s1.setPercentage(85.5);
            s1.setPhone("01700000000");
            s1.setEmail("labib@example.com");

            studentService.addStudent(s1);

            System.out.println("Inserted Student: " + s1);
            System.out.println("All Students:");
            studentService.getAllStudents().forEach(System.out::println);
            System.out.println("ended");


            s1.setPercentage(90.0);
            studentService.updateStudent(s1);
            System.out.println("Updated Student: " + studentService.getStudentById(s1.getId()));
            // You can add some initial data or test the application here
        };
    }

}
