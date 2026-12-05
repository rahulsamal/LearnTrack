
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Enroll student in a course
    public Enrollment enrollStudent(Long studentId, Long courseId)
            throws EntityNotFoundException {

        // Check whether student exists
        Student student = studentService.findStudentById(studentId);

        // Check whether course exists
        Course course = courseService.findCourseById(courseId);

        // Check student status
        if (!student.isActive()) {
            throw new IllegalStateException(
                    "Cannot enroll an inactive student!"
            );
        }

        // Check course status
        if (!course.isActive()) {
            throw new IllegalStateException(
                    "Cannot enroll in an inactive course!"
            );
        }

        // Create enrollment
        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                new Date()
        );

        enrollments.add(enrollment);

        System.out.println("Student enrolled successfully!");
        System.out.println("Enrollment ID: " + enrollment.getId());

        return enrollment;
    }

    // View enrollments for a student
    public List<Enrollment> getEnrollmentsByStudent(Long studentId)
            throws EntityNotFoundException {

        // Verify student exists
        studentService.findStudentById(studentId);

        List<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId().equals(studentId)) {
                result.add(enrollment);
            }
        }

        return result;
    }

    // Update enrollment status
    public void updateEnrollmentStatus(Long enrollmentId,
                                       Enrollment.Status status)
            throws EntityNotFoundException {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId().equals(enrollmentId)) {

                enrollment.setStatus(status);

                System.out.println("Enrollment status updated successfully!");
                return;
            }
        }

        throw new EntityNotFoundException(
                "Enrollment not found with ID: " + enrollmentId
        );
    }

    // View all enrollments
    public List<Enrollment> listEnrollments() {
        return enrollments;
    }
}
