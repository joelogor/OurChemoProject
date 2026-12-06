package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrugs;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {
    private final List<DispensedDrugs> dispensedDrugs = new ArrayList<>();
    private int nextId;

    @Override
    public DispensedDrugs save(DispensedDrugs record) {
        Objects.requireNonNull(record, "dispensed drugs must not be null");
        if (record.getId() == 0) {
            record.setId(++nextId);
        } else {
            nextId = Math.max(nextId, record.getId());
        }
        for (int i = 0; i < dispensedDrugs.size(); i++) {
            if (dispensedDrugs.get(i).getId() == record.getId()) {
                dispensedDrugs.set(i, record);
                return record;
            }
        }
        dispensedDrugs.add(record);
        return record;
    }

    @Override
    public void delete(DispensedDrugs record) {
        if (record != null) {
            dispensedDrugs.removeIf(existing -> existing.getId() == record.getId());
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
    public DispensedDrugs findById(int id) {
        return dispensedDrugs.stream().filter(record -> record.getId() == id).findFirst().orElse(null);
    }

    public boolean isEmpty() {
        return dispensedDrugs.isEmpty();
    }
}
