package university.main;

import university.model.*;
import university.service.*;

public class Main {
    public static void main(String[] args) {

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        Instructor ins = new Instructor(1, "Dr Ahmed", "Computer Science");
        Course course = new Course(1, "OOP", ins);

        Student s1 = new Student(1, "Mohamed", "m@email.com");

        studentService.addStudent(s1);
        courseService.addCourse(course);

        studentService.listStudents();
        courseService.listCourses();

        enrollmentService.enroll(s1, course);
    }
}