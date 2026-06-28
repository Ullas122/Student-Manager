package com.studentmanager.controller;

import com.studentmanager.model.Student;
import com.studentmanager.service.StudentService;

import java.util.List;
import java.util.Optional;

public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public Student addStudent(Student student) {
        return studentService.addStudent(student);
    }

    public Optional<Student> getStudentById(int id) {
        return studentService.getStudentById(id);
    }

    public List<Student> listStudents() {
        return studentService.getAllStudents();
    }

    public boolean updateStudent(Student student) {
        return studentService.updateStudent(student);
    }

    public boolean deleteStudent(int id) {
        return studentService.deleteStudent(id);
    }
}
