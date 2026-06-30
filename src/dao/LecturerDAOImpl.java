package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Lecturer;

public class LecturerDAOImpl implements LecturerDAO {

    @Override
    public void insert(Lecturer l) {
        try {
            Connection conn = Database.getConnection();

            String sql = "INSERT INTO lecturers (nidn, cardID, name) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, l.getNidn());
            ps.setString(2, l.getCardID());
            ps.setString(3, l.getName());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Lecturer l) {
        try {
            Connection conn = Database.getConnection();

            String sql = "UPDATE lecturers SET cardID=?, name=? WHERE nidn=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, l.getCardID());
            ps.setString(2, l.getName());
            ps.setString(3, l.getNidn());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String nidn) {
        try {
            Connection conn = Database.getConnection();

            String sql = "DELETE FROM lecturers WHERE nidn=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nidn);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Lecturer getByNidn(String nidn) {
        Lecturer l = null;

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM lecturers WHERE nidn=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nidn);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                l = new Lecturer();
                l.setNidn(rs.getString("nidn"));
                l.setCardID(rs.getString("cardID"));
                l.setName(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return l;
    }

    @Override
    public List<Lecturer> getAll() {
        List<Lecturer> list = new ArrayList<>();

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM lecturers";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Lecturer l = new Lecturer();

                l.setNidn(rs.getString("nidn"));
                l.setCardID(rs.getString("cardID"));
                l.setName(rs.getString("name"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Lecturer> search(String keyword) {
        List<Lecturer> list = new ArrayList<>();

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM lecturers WHERE nidn LIKE ? OR name LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Lecturer l = new Lecturer();

                l.setNidn(rs.getString("nidn"));
                l.setCardID(rs.getString("cardID"));
                l.setName(rs.getString("name"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}