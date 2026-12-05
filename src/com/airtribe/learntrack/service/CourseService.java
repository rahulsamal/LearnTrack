
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    // 1. Add Course
    public Course addCourse(String courseName,
                            String description,
                            int durationInWeeks) {

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                courseName,
                description,
                durationInWeeks,
                true
        );

        courses.add(course);

        System.out.println("Course added successfully!");
        System.out.println("Generated Course ID: " + course.getId());

        return course;
    }

    // 2. View All Courses
    public List<Course> listCourses() {
        return courses;
    }

    // 3. Find Course By ID
    public Course findCourseById(Long id)
            throws EntityNotFoundException {

        for (Course course : courses) {

            if (course.getId().equals(id)) {
                return course;
            }
        }

        throw new EntityNotFoundException(
                "Course not found with ID: " + id
        );
    }

    // 4. Activate Course
    public void activateCourse(Long id)
            throws EntityNotFoundException {

        Course course = findCourseById(id);
        course.setActive(true);

        System.out.println("Course activated successfully!");
    }

    // 5. Deactivate Course
    public void deactivateCourse(Long id)
            throws EntityNotFoundException {

        Course course = findCourseById(id);
        course.setActive(false);

        System.out.println("Course deactivated successfully!");
    }

    // 6. Update Course
    public void updateCourse(Long id,
                             String courseName,
                             String description,
                             int durationInWeeks)
            throws EntityNotFoundException {

        Course course = findCourseById(id);

        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);

        System.out.println("Course updated successfully!");
    }
}
