package controller;

import dao.LecturerDAO;
import dao.LecturerDAOImpl;
import java.util.List;
import model.Lecturer;

public class LecturerController {

    private LecturerDAO dao;

    public LecturerController() {
        dao = new LecturerDAOImpl();
    }

    public void addLecturer(Lecturer l) {
        dao.insert(l);
    }

    public void updateLecturer(Lecturer l) {
        dao.update(l);
    }

    public void deleteLecturer(String nidn) {
        dao.delete(nidn);
    }

    public List<Lecturer> getAllLecturers() {
        return dao.getAll();
    }

    public List<Lecturer> searchLecturer(String keyword) {
        return dao.search(keyword);
    }
}