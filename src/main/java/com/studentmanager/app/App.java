package com.studentmanager.app;

import com.studentmanager.controller.StudentController;
import com.studentmanager.dao.JdbcStudentDao;
import com.studentmanager.model.Student;
import com.studentmanager.service.StudentService;

public class App {
    public static void main(String[] args) {
        try {
            StudentController controller = new StudentController(new StudentService(new JdbcStudentDao()));

            Student student = new Student();
            student.setFirstName("Alice");
            student.setLastName("Smith");
            student.setEmail("alice@example.com");
            student.setPhone("1234567890");
            student.setDepartmentId(1);

            Student created = controller.addStudent(student);
            System.out.println("Created student with id: " + created.getId());
        } catch (RuntimeException ex) {
            System.err.println(
                    "Unable to connect to the database. Make sure MySQL is running and the schema has been imported.");
            ex.printStackTrace();
        }
    }
}
