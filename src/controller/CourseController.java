package controller;

import dao.CourseDAO;
import dao.CourseDAOImpl;
import java.util.List;
import model.Course;

public class CourseController {

    private CourseDAO dao;

    public CourseController() {
        dao = new CourseDAOImpl();
    }

    public void addCourse(Course c) {
        dao.insert(c);
    }

    public void updateCourse(Course c) {
        dao.update(c);
    }

    public void deleteCourse(String courseId) {
        dao.delete(courseId);
    }

    public List<Course> getAllCourse() {
        return dao.getAll();
    }

    public Course getCourseById(String courseId) {
        return dao.getById(courseId);
    }
}