package com.studentmanager.service;

import com.studentmanager.dao.StudentDao;
import com.studentmanager.model.Student;

import java.util.List;
import java.util.Optional;

public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public Student addStudent(Student student) {
        int id = studentDao.save(student);
        student.setId(id);
        return student;
    }

    public Optional<Student> getStudentById(int id) {
        return studentDao.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }

    public boolean updateStudent(Student student) {
        return studentDao.update(student);
    }

    public boolean deleteStudent(int id) {
        return studentDao.delete(id);
    }
}
