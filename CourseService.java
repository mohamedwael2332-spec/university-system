package university.service;

import university.model.Course;
import java.util.ArrayList;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void listCourses() {
        for (Course c : courses) {
            System.out.println(c.getId() + " - " + c.getTitle());
        }
    }
}

    
