package com.example.studentmanagement.model;

import jakarta.validation.constraints.*;

public class Student {
    private Long id;
    @NotBlank(message = "Имя обязательно")
    @Size(min = 2, max = 50, message = "Имя должно быть от 2 до 50 символов")
    private String firstName;
    @NotBlank(message = "Фамилия обязательна")
    private String lastName;
    @Email(message = "Некорректный email")
    @NotBlank(message = "Email обязателен")
    private String email;
    @NotBlank(message = "Курс обязателен")
    private String course;
    @Min(value = 1, message = "Год должен быть от 1 до 5")
    @Max(value = 5, message = "Год должен быть от 1 до 5")
    private Integer year;

    public Student() {}

    public Student(Long id, String firstName, String lastName, String email, String course, Integer year) {
        this.id = id;
        this.firstName = firstName;

        this.lastName = lastName;
        this.email = email;
        this.course = course;
        this.year = year;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}
