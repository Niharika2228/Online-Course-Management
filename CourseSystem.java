class Course {

    String courseName;
    String courseId;
    String duration;

    Course(String name, String id, String dur) {
        courseName = name;
        courseId = id;
        duration = dur;
    }

    void displayCourse() {
        System.out.println("Course Name : " + courseName);
        System.out.println("Course ID   : " + courseId);
        System.out.println("Duration    : " + duration);
    }
}


class Student {

    String studentName;
    String studentId;
    int progress;
    Course enrolledCourse;

    Student(String name, String id) {
        studentName = name;
        studentId = id;
        progress = 0;
    }

    void enroll(Course c) {
        enrolledCourse = c;
        System.out.println(studentName + " enrolled in " + c.courseName);
    }

    void updateProgress(int value) {
        progress = value;
    }

    void displayStudent() {
        System.out.println("Student Name : " + studentName);
        System.out.println("Student ID   : " + studentId);

        if (enrolledCourse != null) {
            System.out.println("Course       : " + enrolledCourse.courseName);
        } else {
            System.out.println("Course       : Not Enrolled");
        }

        System.out.println("Progress     : " + progress + "%");

    }
}


public class CourseSystem {

    public static void main(String[] args) {

        // Create Course Objects
        Course c1 = new Course("Java Programming", "C101", "3 Months");
        Course c2 = new Course("Web Development", "C102", "4 Months");

        // Create Student Objects
        Student s1 = new Student("Nilesh", "S001");
        Student s2 = new Student("Niharika", "S002");

        // Enroll Students
        s1.enroll(c1);
        s2.enroll(c1);

        // Update Progress
        s1.updateProgress(80);
        s2.updateProgress(65);

        // Display Course Details
        System.out.println("\nCourse Details:");
        c1.displayCourse();

        System.out.println("\nEnrolled Students:");
        s1.displayStudent();
        s2.displayStudent();
    }
}