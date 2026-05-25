package org.example.th.controller;

import lombok.RequiredArgsConstructor;
import org.example.th.entity.Student;
import org.example.th.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    @GetMapping
    public ResponseEntity<List<Student>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> findById(@PathVariable Long id) {
        Student student = studentService.findById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }
    @PostMapping
    public ResponseEntity<Student> save(@RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.save(student));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id,@RequestBody Student student) {
        Student student1 = studentService.findById(id);
        if (student1 == null) {
            return ResponseEntity.notFound().build();
        }
        student1.setEmail(student.getEmail());
        student1.setFullName(student.getFullName());
        student1.setGpa(student.getGpa());
        return ResponseEntity.ok(studentService.save(student1));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Student> patch(@PathVariable Long id,@RequestBody Map<String, Object> map) {
        Student student = studentService.findById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        if (map.containsKey("fullName")) {
            student.setFullName((String) map.get("fullName"));
        }
        if (map.containsKey("email")) {
            student.setEmail((String) map.get("email"));
        }
        if (map.containsKey("gpa")) {
            student.setGpa(Double.parseDouble((String) map.get("gpa")));
        }
        return ResponseEntity.ok(studentService.save(student));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Student> delete(@PathVariable Long id) {
        Student student = studentService.findById(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
