package com.example.crud.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.crud.entity.Student;
import com.example.crud.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(Student student) {
        return repo.save(student);
    }

    public void deleteStudentById(Long id) {
        repo.deleteById(id);
    }
}
