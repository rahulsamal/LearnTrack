
## Submission Details

- Project Name: LearnTrack
- Language: Java
- Storage: In-memory using ArrayList
- Build Tool: IntelliJ IDEA
- Submission Branch: feature/learntrack-submission

Project Structure Diagram:

LearnTrack/
│
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/
│       │   ├── Person.java
│       │   ├── Student.java
│       │   ├── Course.java
│       │   └── Enrollment.java
│       │
│       ├── service/
│       │   ├── StudentService.java
│       │   ├── CourseService.java
│       │   └── EnrollmentService.java
│       │
│       ├── util/
│       │   └── IdGenerator.java
│       │
│       ├── exception/
│       │   └── EntityNotFoundException.java
│       │
│       └── Main.java
│
├── README.md
└── docs/
└── Design_Notes.md

## Project Description----------------------------------

The application supports:

- Student management
- Course management
- Student enrollment
- ID generation
- Activation and deactivation
- Enrollment status management

## Technologies Used

- Java
- OOP Concepts
- ArrayList
- Exception Handling
- IntelliJ IDEA

## Project Structure

- entity: Contains Student, Person, Course and Enrollment.
- service: Contains business logic.
- util: Contains ID generation utility.
- exception: Contains custom exceptions.
- Main.java: Console menu application.

## How to Run

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Configure the JDK.
4. Open Main.java.
5. Run the Main class.

## Data Storage

All application data is stored in ArrayLists.
Data is maintained in memory and is not
persisted after the application terminates.
