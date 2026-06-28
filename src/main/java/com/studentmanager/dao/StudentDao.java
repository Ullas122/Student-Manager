package com.studentmanager.dao;

import com.studentmanager.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {
    int save(Student student);

    Optional<Student> findById(int id);

    List<Student> findAll();

    boolean update(Student student);

    boolean delete(int id);
}
