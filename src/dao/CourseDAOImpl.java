package dao;

import config.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Course;

public class CourseDAOImpl implements CourseDAO {

    @Override
    public void insert(Course c) {
        try {
            Connection conn = Database.getConnection();

            String sql = "INSERT INTO course (code, courseName, sks) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getCode());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getSks());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Course c) {
        try {
            Connection conn = Database.getConnection();

            String sql = "UPDATE course SET courseName=?, sks=? WHERE code=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, c.getCourseName());
            ps.setInt(2, c.getSks());
            ps.setString(3, c.getCode());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String code) {
        try {
            Connection conn = Database.getConnection();

            String sql = "DELETE FROM course WHERE code=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, code);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Course getById(String code) {
        Course c = null;

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM course WHERE code=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, code);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Course();
                c.setCode(rs.getString("code"));
                c.setCourseName(rs.getString("courseName"));
                c.setSks(rs.getInt("sks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }

    @Override
    public List<Course> getAll() {
        List<Course> list = new ArrayList<>();

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM course";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course c = new Course();

                c.setCode(rs.getString("code"));
                c.setCourseName(rs.getString("courseName"));
                c.setSks(rs.getInt("sks"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}