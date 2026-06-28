package com.studentmanager.service;

import com.studentmanager.dao.StudentDao;
import com.studentmanager.model.Student;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentServiceTest {

    @Test
    void shouldAddStudentAndPersistIt() throws Exception {
        InMemoryStudentDao dao = new InMemoryStudentDao();
        StudentService service = new StudentService(dao);

        Student student = new Student();
        student.setFirstName("Jane");
        student.setLastName("Doe");
        student.setEmail("jane@example.com");
        student.setPhone("5550100");
        student.setDepartmentId(1);

        Student saved = service.addStudent(student);

        assertTrue(saved.getId() > 0);
        assertEquals(1, dao.findAll().size());
        assertEquals("Jane", dao.findAll().get(0).getFirstName());
    }

    private static class InMemoryStudentDao implements StudentDao {
        private final List<Student> students = new ArrayList<>();
        private int nextId = 1;

        @Override
        public int save(Student student) {
            student.setId(nextId++);
            students.add(student);
            return student.getId();
        }

        @Override
        public Optional<Student> findById(int id) {
            return students.stream().filter(s -> s.getId() == id).findFirst();
        }

        @Override
        public List<Student> findAll() {
            return new ArrayList<>(students);
        }

        @Override
        public boolean update(Student student) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getId() == student.getId()) {
                    students.set(i, student);
                    return true;
                }
            }
            return false;
        }

        @Override
        public boolean delete(int id) {
            return students.removeIf(student -> student.getId() == id);
        }
    }
}
