package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.KRS;

public class KRSDAOImpl implements KRSDAO {

    @Override
    public void insert(KRS krs) {
        try {
            Connection conn = Database.getConnection();

            String sql = "INSERT INTO krs (nim, courseCode, semester, tugas, uts, uas, nilaiAkhir, nilaiHuruf) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, krs.getNim());
            ps.setString(2, krs.getCourseCode());
            ps.setInt(3, krs.getSemester());
            ps.setDouble(4, krs.getTugas());
            ps.setDouble(5, krs.getUts());
            ps.setDouble(6, krs.getUas());
            ps.setDouble(7, krs.getNilaiAkhir());
            ps.setString(8, krs.getNilaiHuruf());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(KRS krs) {
        try {
            Connection conn = Database.getConnection();

            String sql = "UPDATE krs SET nim=?, courseCode=?, semester=?, tugas=?, uts=?, uas=?, nilaiAkhir=?, nilaiHuruf=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, krs.getNim());
            ps.setString(2, krs.getCourseCode());
            ps.setInt(3, krs.getSemester());
            ps.setDouble(4, krs.getTugas());
            ps.setDouble(5, krs.getUts());
            ps.setDouble(6, krs.getUas());
            ps.setDouble(7, krs.getNilaiAkhir());
            ps.setString(8, krs.getNilaiHuruf());
            ps.setInt(9, krs.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        try {
            Connection conn = Database.getConnection();

            String sql = "DELETE FROM krs WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public KRS getById(int id) {
        KRS krs = null;

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM krs WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                krs = new KRS();
                krs.setId(rs.getInt("id"));
                krs.setNim(rs.getString("nim"));
                krs.setCourseCode(rs.getString("courseCode"));
                krs.setSemester(rs.getInt("semester"));
                krs.setTugas(rs.getDouble("tugas"));
                krs.setUts(rs.getDouble("uts"));
                krs.setUas(rs.getDouble("uas"));
                krs.setNilaiAkhir(rs.getDouble("nilaiAkhir"));
                krs.setNilaiHuruf(rs.getString("nilaiHuruf"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return krs;
    }

    @Override
    public List<KRS> getAll() {
        List<KRS> list = new ArrayList<>();

        try {
            Connection conn = Database.getConnection();

            String sql = "SELECT * FROM krs";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                KRS krs = new KRS();

                krs.setId(rs.getInt("id"));
                krs.setNim(rs.getString("nim"));
                krs.setCourseCode(rs.getString("courseCode"));
                krs.setSemester(rs.getInt("semester"));
                krs.setTugas(rs.getDouble("tugas"));
                krs.setUts(rs.getDouble("uts"));
                krs.setUas(rs.getDouble("uas"));
                krs.setNilaiAkhir(rs.getDouble("nilaiAkhir"));
                krs.setNilaiHuruf(rs.getString("nilaiHuruf"));

                list.add(krs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}