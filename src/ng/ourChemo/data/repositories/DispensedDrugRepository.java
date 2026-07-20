package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import ng.ourChemo.data.models.User;

public interface DispensedDrugRepository {
    User save(User user);
    void delete(User user);

    DispensedDrug save(DispensedDrug dispensedDrug);

    void delete(DispensedDrug dispensedDrug);

    void deleteAll();
    long count();
    DispensedDrug findById(int id);

}
