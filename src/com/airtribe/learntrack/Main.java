
package com.airtribe.learntrack;

import com.airtribe.learntrack.service.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize services
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();

        EnrollmentService enrollmentService =
                new EnrollmentService(studentService, courseService);

        boolean running = true;

        while (running) {

            System.out.println("\n===== LEARNTRACK =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        studentMenu(sc, studentService);
                        break;

                    case 2:
                        courseMenu(sc, courseService);
                        break;

                    case 3:
                        enrollmentMenu(sc, enrollmentService);
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;

                    default:
                        System.out.println("Invalid menu option!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static int readChoice(Scanner sc) {
        return Integer.parseInt(sc.nextLine());
    }

    private static void studentMenu(
            Scanner sc, StudentService service) {

        // Implement student operations here
        System.out.println("Student Management selected");
    }

    private static void courseMenu(
            Scanner sc, CourseService service) {

        // Implement course operations here
        System.out.println("Course Management selected");
    }

    private static void enrollmentMenu(
            Scanner sc, EnrollmentService service) {

        // Implement enrollment operations here
        System.out.println("Enrollment Management selected");
    }
}
