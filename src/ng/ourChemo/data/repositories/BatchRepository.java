package ng.ourChemo.data.repositories;


import ng.ourChemo.data.models.Batch;

public interface BatchRepository {

    Batch save(Batch batch);

    void delete(Batch batch);

    void deleteAll();

    long count();

    Batch findById(int id);
}
