package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

public interface DrugRepository {

    Drug save(Drug drug);

    void delete(Drug drug);

    void deleteAll();

    long count();

    Drug findById(int id);

    Drug findByNameAndBrand(String name, String brand);

    void deleteById(int id);

    boolean existsByNameAndBrandAndIdNot(String name, String brand, int id);
}
