package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;

public interface DispensedDrugRepository {

    DispensedDrug save(DispensedDrug dispensedDrug);

    void delete(DispensedDrug dispensedDrug);

    void deleteAll();

    long count();

    DispensedDrug findById(int id);

}
