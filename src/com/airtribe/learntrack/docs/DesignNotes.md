
# Design Notes

## 1. Why ArrayList instead of Array?

ArrayList was used because its size can grow
dynamically whenever new students, courses,
or enrollments are added.

Unlike arrays, ArrayList does not require
a fixed size during initialization.

It also provides useful methods such as:
- add()
- remove()
- get()
- size()
- contains()

## 2. Where Static Members Are Used

Static members are used in IdGenerator.

The studentIdCounter, courseIdCounter,
and enrollmentIdCounter variables are static.

This ensures that all objects share the
same counters.

Static methods allow ID generation without
creating an IdGenerator object.

## 3. Where Inheritance Is Used

Student extends Person.

Person contains common fields such as:
- id
- firstName
- lastName
- email

Student inherits these fields and adds
its own properties such as batch and active.

This avoids code duplication and improves
code reusability.

## 4. Exception Handling

EntityNotFoundException is a custom exception
used when a requested student or course
does not exist.

Try-catch blocks handle invalid user input
and prevent unexpected application crashes.

## 5. Service Layer

Separate service classes manage business logic.

StudentService handles student operations.
CourseService handles course operations.
EnrollmentService handles enrollment operations.

Main.java handles console input and menus.
