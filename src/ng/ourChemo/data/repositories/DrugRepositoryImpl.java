package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class DrugRepositoryImpl implements DrugRepository {
    private final List<Drug> drugs = new ArrayList<>();
    private int nextId;

    @Override
    public Drug save(Drug drug) {
        Objects.requireNonNull(drug, "drug must not be null");
        if (drug.getId() == 0) {
            drug.setId(++nextId);
        } else {
            nextId = Math.max(nextId, drug.getId());
        }
        replaceOrAdd(drug);
        return drug;
    }

    @Override
    public void delete(Drug drug) {
        if (drug != null) {
            drugs.removeIf(existing -> existing.getId() == drug.getId());
        }
    }

    @Override
    public void deleteAll() {
        drugs.clear();
        nextId = 0;
    }

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public Drug findById(int id) {
        return drugs.stream().filter(drug -> drug.getId() == id).findFirst().orElse(null);
    }

    @Override
    public Drug findByNameAndBrand(String name, String brand) {
        return drugs.stream()
                .filter(drug -> Objects.equals(drug.getName(), name) && Objects.equals(drug.getBrand(), brand))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void deleteById(int id) {
        drugs.removeIf(drug -> drug.getId() == id);
    }

    @Override
    public boolean existsByNameAndBrandAndIdNot(String name, String brand, int id) {

        for (Drug drug : drugs) {

            if (drug.getId() != id
                    && drug.getName().equalsIgnoreCase(name)
                    && drug.getBrand().equalsIgnoreCase(brand)) {

                return true;
            }
        }

        return false;
    }

    public boolean isEmpty() {
        return drugs.isEmpty();
    }

    private void replaceOrAdd(Drug drug) {
        for (int i = 0; i < drugs.size(); i++) {
            if (drugs.get(i).getId() == drug.getId()) {
                drugs.set(i, drug);
                return;
            }
        }
        drugs.add(drug);
    }
}
