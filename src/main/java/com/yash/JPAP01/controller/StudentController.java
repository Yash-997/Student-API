package com.yash.JPAP01.controller;

import com.yash.JPAP01.entity.Student;
import com.yash.JPAP01.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentRepository.save(student);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getStudent(){
        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id){
        Student student = studentRepository.findById(id).orElse(null);
        if(student==null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(student);
    }

    @PatchMapping("/{id}/email")
    public ResponseEntity<Void> updateEmail(@PathVariable Long id, @RequestBody String newEmail){
        Student student = studentRepository.findById(id).orElse(null);
        if(student==null) return ResponseEntity.notFound().build();
        student.setEmail(newEmail);
        studentRepository.save(student);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/name")
    public ResponseEntity<Void> updateName(@PathVariable Long id, @RequestBody String newName){
        Student student = studentRepository.findById(id).orElse(null);
        if(student==null) return ResponseEntity.notFound().build();
        student.setName(newName);
        studentRepository.save(student);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        if(!studentRepository.existsById(id))
            return ResponseEntity.notFound().build();
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
