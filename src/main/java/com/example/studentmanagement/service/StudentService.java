package com.example.studentmanagement.service;


import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    public StudentService() {

    // Добавляем тестовых студентов
        students.add(new Student(idGenerator.getAndIncrement(),
                "Иван", "Иванов","ivan@example.com","Информатика", 2));
        students.add(new Student(idGenerator.getAndIncrement(),
                "Мария", "Петрова","maria@example.com","Математика", 3));
        students.add(new Student(idGenerator.getAndIncrement(),
                "Алексей", "Сидоров","alex@example.com","Физика", 1));
    }
    // Получить всех студентов
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }
    // Найти студента по ID
    public Student findById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(id));

    }
    // Создать студента
    public Student create(Student student) {
        student.setId(idGenerator.getAndIncrement());
        students.add(student);
        return student;
    }
    // Обновить студента
    public Student update(Long id, Student updatedStudent) {
        Student student = findById(id); // проверяем существование
        student.setFirstName(updatedStudent.getFirstName());
        student.setLastName(updatedStudent.getLastName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());
        student.setYear(updatedStudent.getYear());
        return student;
    }
    // Удалить студента
    public void deleteById(Long id) {
        Student student = findById(id); // проверяем существование
        students.remove(student);
    }
    // Поиск по имени или email
    public List<Student> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return findAll();
        }
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s ->
                        s.getFirstName().toLowerCase().contains(lowerQuery) ||
                                s.getLastName().toLowerCase().contains(lowerQuery) ||
                                s.getEmail().toLowerCase().contains(lowerQuery)
                )
                .collect(Collectors.toList());

    }
}
