package org.example.th.service;

import lombok.RequiredArgsConstructor;
import org.example.th.entity.Student;
import org.example.th.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
    public Student findById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }
    public Student save(Student student) {
        return studentRepository.save(student);
    }
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

}
