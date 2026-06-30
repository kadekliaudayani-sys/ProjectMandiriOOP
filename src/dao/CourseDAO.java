package dao;

import java.util.List;
import model.Course;

public interface CourseDAO {

    void insert(Course course);

    void update(Course course);

    void delete(String courseId);

    Course getById(String courseId);

    List<Course> getAll();
}