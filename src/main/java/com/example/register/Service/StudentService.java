package com.example.register.Service;

import com.example.register.entity.Student;
import com.example.register.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student getByUsername(String username) {
        return studentRepository.findByUserName(username).orElse(null);
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

}
