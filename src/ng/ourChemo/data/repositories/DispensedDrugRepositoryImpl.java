package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import ng.ourChemo.data.models.DispensedDrugs;
import ng.ourChemo.data.models.User;

import java.util.ArrayList;
import java.util.List;

public class DispensedDrugRepositoryImpl implements DispensedDrugRepository {
    private List<DispensedDrug> dispensedDrugList = new ArrayList<>();
    private int count;
    int idCounter;
    @Override
    public DispensedDrug save(DispensedDrug dispensedDrug) {
        if(isNew(dispensedDrug))saveNew(dispensedDrug);
        else {
            update(dispensedDrug);
        }
        count++;
        return dispensedDrug;

    }


    @Override
    public void delete(DispensedDrug dispensedDrug) {

        dispensedDrugList.remove(dispensedDrug);
        count--;

    }


    @Override
    public void deleteAll() {
        dispensedDrugList.clear();


    }

    @Override
    public long count() {
        return dispensedDrugList.size();
    }

    @Override
    public DispensedDrug findById(int id) {
        for(DispensedDrug dispensedDrug:dispensedDrugList)
            if(dispensedDrug.getId() == id)return dispensedDrug;
        return null;
    }
    @Override
    public User save(User user) {
        return null;
    }

    @Override
    public void delete(User user) {

    }

    public boolean isEmpty() {
        if(dispensedDrugList.isEmpty())return true;
        return false;
    }

    public boolean isNew(DispensedDrug dispensedDrug) {
        return dispensedDrug.getId() == 0;

    }
    public void saveNew(DispensedDrug dispensedDrug){

        dispensedDrug.setId(++idCounter);
        dispensedDrugList.add(dispensedDrug);

    }
    public void update(DispensedDrug dispensedDrug){
        deleteById(dispensedDrug.getId());
        dispensedDrugList.add(dispensedDrug);
    }

    private void deleteById(int id) {
        for(DispensedDrug dispensedDrug: dispensedDrugList){
            if(dispensedDrug.getId() == id)dispensedDrugList.remove(dispensedDrug);
            return;
        }

    }
}