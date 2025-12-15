package university.service;

import university.model.*;

import java.util.ArrayList;

import University.model.Course;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enroll(Student student, Course course) {
        enrollments.add(new Enrollment(student, course));
        System.out.println(student.getName() + " enrolled in " + course.getTitle());
    }
}