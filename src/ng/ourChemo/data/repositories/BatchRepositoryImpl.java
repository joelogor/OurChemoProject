package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Batch;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Repository
public class BatchRepositoryImpl implements BatchRepository {
    private final List<Batch> batches = new ArrayList<>();
    private int nextId;

    @Override
    public Batch save(Batch batch) {
        Objects.requireNonNull(batch, "batch must not be null");
        if (batch.getBatchId() == 0) {
            batch.setBatchId(++nextId);
        } else {
            nextId = Math.max(nextId, batch.getBatchId());
        }
        for (int i = 0; i < batches.size(); i++) {
            if (batches.get(i).getBatchId() == batch.getBatchId()) {
                batches.set(i, batch);
                return batch;
            }
        }
        batches.add(batch);
        return batch;
    }

    @Override
    public void delete(Batch batch) {
        if (batch != null) {
            batches.removeIf(existing -> existing.getBatchId() == batch.getBatchId());
        }
    }

    @Override
    public void deleteAll() {
        batches.clear();
        nextId = 0;
    }

    @Override
    public long count() {
        return batches.size();
    }

    @Override
    public Batch findById(int id) {
        return batches.stream().filter(batch -> batch.getBatchId() == id).findFirst().orElse(null);
    }
}
