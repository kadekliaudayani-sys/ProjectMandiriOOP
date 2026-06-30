package dao;

import java.util.List;
import model.Student;

public interface StudentDAO {

    void insert(Student student);

    void update(Student student);

    void delete(String nim);

    Student getByNim(String nim);

    List<Student> getAll();
}