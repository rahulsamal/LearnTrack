
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    // Add student
    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        Student student = new Student(
                firstName, lastName, email, batch, true
        );

        students.add(student);
        return student;
    }

    // View all students
    public List<Student> listStudents() {
        return students;
    }

    // Search student by ID
    public Student findStudentById(Long id)
            throws EntityNotFoundException {

        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }

        throw new EntityNotFoundException(
                "Student not found with ID: " + id
        );
    }

    // Deactivate student instead of deleting
    public void deactivateStudent(Long id)
            throws EntityNotFoundException {

        Student student = findStudentById(id);
        student.setActive(false);
    }

    // Update student
    public void updateStudent(Long id, String batch)
            throws EntityNotFoundException {

        Student student = findStudentById(id);
        student.setBatch(batch);
    }
}
