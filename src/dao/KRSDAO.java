package dao;

import java.util.List;
import model.KRS;

public interface KRSDAO {

    void insert(KRS krs);

    void update(KRS krs);

    void delete(int id);

    KRS getById(int id);

    List<KRS> getAll();
}