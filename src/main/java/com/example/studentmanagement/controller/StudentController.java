package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;


    // GET /api/students - получить всех студентов
    @GetMapping
    public List<Student> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy
    ) {

        List<Student> students = new ArrayList<>(studentService.findAll());

        // СОРТИРОВКА
        if ("lastName".equals(sortBy)) {
            students.sort(Comparator.comparing(Student::getLastName));
        } else if ("year".equals(sortBy)) {
            students.sort(Comparator.comparing(Student::getYear));
        }

        // ПАГИНАЦИЯ
        int start = page * size;
        int end = Math.min(start + size, students.size());

        if (start >= students.size()) {
            return List.of();
        }

        return students.subList(start, end);
    }
    // GET /api/students/{id} - получить студента по ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.findById(id);
    }

    // POST /api/students - создать нового студента
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        Student created = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
// PUT /api/students/{id} - обновить студента
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student
            student) {

        return studentService.update(id, student);
    }
    // DELETE /api/students/{id} - удалить студента
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    // GET /api/students/search?query=Ivan - поиск студентов
    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String query) {
        return studentService.search(query);
    }

}
