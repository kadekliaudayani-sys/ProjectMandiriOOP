package controller;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import java.util.List;
import model.Student;

public class StudentController {

    private StudentDAO studentDAO;

    public StudentController() {
        studentDAO = new StudentDAOImpl();
    }

    public void addStudent(Student student) {
        studentDAO.insert(student);
    }

    public void updateStudent(Student student) {
        studentDAO.update(student);
    }

    public void deleteStudent(String nim) {
        studentDAO.delete(nim);
    }

    public Student getStudentByNim(String nim) {
        return studentDAO.getByNim(nim);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAll();
    }
}