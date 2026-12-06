package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class DispensedDrugRepositoryImpl implements DispensedDrugRepository {
    private final List<DispensedDrug> dispensedDrugs = new ArrayList<>();
    private int nextId;

    @Override
    public DispensedDrug save(DispensedDrug dispensedDrug) {
        Objects.requireNonNull(dispensedDrug, "dispensed drug must not be null");
        if (dispensedDrug.getId() == 0) {
            dispensedDrug.setId(++nextId);
        } else {
            nextId = Math.max(nextId, dispensedDrug.getId());
        }
        for (int i = 0; i < dispensedDrugs.size(); i++) {
            if (dispensedDrugs.get(i).getId() == dispensedDrug.getId()) {
                dispensedDrugs.set(i, dispensedDrug);
                return dispensedDrug;
            }
        }
        dispensedDrugs.add(dispensedDrug);
        return dispensedDrug;
    }

    @Override
    public void delete(DispensedDrug dispensedDrug) {
        if (dispensedDrug != null) {
            dispensedDrugs.removeIf(existing -> existing.getId() == dispensedDrug.getId());
        }
    }

    @Override
    public void deleteAll() {
        dispensedDrugs.clear();
        nextId = 0;
    }

    @Override
    public long count() {
        return dispensedDrugs.size();
    }

    @Override
    public DispensedDrug findById(int id) {
        return dispensedDrugs.stream().filter(drug -> drug.getId() == id).findFirst().orElse(null);
    }

    public boolean isEmpty() {
        return dispensedDrugs.isEmpty();
    }
}
