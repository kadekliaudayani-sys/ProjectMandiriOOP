package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void insert(Student student) {
        try {
            Connection conn = Database.getConnection();

            String sql = "INSERT INTO students(nim, cardID, name, studiProgram) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, student.getNim());
            ps.setString(2, student.getCardID());
            ps.setString(3, student.getName());
            ps.setString(4, student.getStudiProgram());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Student student) {
        try {
            Connection conn = Database.getConnection();

            String sql = "UPDATE students SET cardID=?, name=?, studiProgram=? WHERE nim=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, student.getCardID());
            ps.setString(2, student.getName());
            ps.setString(3, student.getStudiProgram());
            ps.setString(4, student.getNim());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String nim) {
        try {
            Connection conn = Database.getConnection();

            String sql = "DELETE FROM students WHERE nim=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nim);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Student getByNim(String nim) {
        Student student = null;

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM students WHERE nim=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nim);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                student = new Student();
                student.setNim(rs.getString("nim"));
                student.setCardID(rs.getString("cardID"));
                student.setName(rs.getString("name"));
                student.setStudiProgram(rs.getString("studiProgram"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return student;
    }

    @Override
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student student = new Student();

                student.setNim(rs.getString("nim"));
                student.setCardID(rs.getString("cardID"));
                student.setName(rs.getString("name"));
                student.setStudiProgram(rs.getString("studiProgram"));

                list.add(student);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}