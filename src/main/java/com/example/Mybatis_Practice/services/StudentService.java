package com.example.Mybatis_Practice.services;

import lombok.AllArgsConstructor;
import com.example.Mybatis_Practice.mappers.StudentMapper;
import com.example.Mybatis_Practice.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class StudentService {
    private final StudentMapper studentMapper;
    public List<Student> getAllStudents() {
        return studentMapper.getAll();
    }

    public Student getStudentById(int id) {
        return studentMapper.getById(id);
    }

    public void addStudent(Student student) {
        studentMapper.insert(student);
    }

    public void updateStudent(Student student) {
        studentMapper.update(student);
    }

    public void deleteStudent(int id) {
        studentMapper.delete(id);
    }
}
