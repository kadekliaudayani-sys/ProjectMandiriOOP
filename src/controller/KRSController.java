package controller;

import dao.KRSDAO;
import dao.KRSDAOImpl;
import java.util.List;
import model.KRS;

public class KRSController {

    private KRSDAO dao;

    public KRSController() {
        dao = new KRSDAOImpl();
    }

    public void addKRS(KRS krs) {
        
        double nilaiAkhir = (krs.getTugas() * 0.3)
                + (krs.getUts() * 0.3)
                + (krs.getUas() * 0.4);

        krs.setNilaiAkhir(nilaiAkhir);

        // Tentukan nilai huruf
        if (nilaiAkhir >= 85) {
            krs.setNilaiHuruf("A");
        } else if (nilaiAkhir >= 70) {
            krs.setNilaiHuruf("B");
        } else if (nilaiAkhir >= 55) {
            krs.setNilaiHuruf("C");
        } else if (nilaiAkhir >= 40) {
            krs.setNilaiHuruf("D");
        } else {
            krs.setNilaiHuruf("E");
        }

        dao.insert(krs);
    }

    public void updateKRS(KRS krs) {
        dao.update(krs);
    }

    public void deleteKRS(int id) {
        dao.delete(id);
    }

    public List<KRS> getAllKRS() {
        return dao.getAll();
    }

    public KRS getKRSById(int id) {
        return dao.getById(id);
    }
}