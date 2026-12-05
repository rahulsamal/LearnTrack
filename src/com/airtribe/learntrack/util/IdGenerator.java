package com.airtribe.learntrack.util;

public class IdGenerator {

    private static long studentIdCounter = 100;
    private static long courseIdCounter = 500;
    private static long enrollmentIdCounter = 8000;

    public static long getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }


    public static long getNextStudentId() {
        return ++studentIdCounter;
    }

    public static long getNextCourseId() {
        return ++courseIdCounter;
    }
}
