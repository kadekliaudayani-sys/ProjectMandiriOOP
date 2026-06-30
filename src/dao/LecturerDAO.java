package dao;

import java.util.List;
import model.Lecturer;

public interface LecturerDAO {

    void insert(Lecturer lecturer);

    void update(Lecturer lecturer);

    void delete(String nidn);

    Lecturer getByNidn(String nidn);

    List<Lecturer> getAll();
    List<Lecturer> search(String keyword);
}