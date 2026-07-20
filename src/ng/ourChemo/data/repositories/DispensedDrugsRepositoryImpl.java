package ng.ourChemo.data.repositories;


import ng.ourChemo.data.models.DispensedDrugs;

import java.util.ArrayList;
import java.util.List;

public class DispensedDrugsRepositoryImpl implements  DispensedDrugsRepository {
    private List<DispensedDrugs> dispensedDrugsList = new ArrayList<>();
    private int count;
    int idCounter;
    @Override
    public DispensedDrugs save(DispensedDrugs dispensedDrugs) {
       if(isNew(dispensedDrugs))saveNew(dispensedDrugs);
       else {
           update(dispensedDrugs);
       }
        count++;
        return dispensedDrugs;

    }


    @Override
    public void delete(DispensedDrugs dispensedDrugs) {

            dispensedDrugsList.remove(dispensedDrugs);
            count--;



    }

    @Override
    public void deleteAll() {
        dispensedDrugsList.clear();


    }

    @Override
    public long count() {
        return dispensedDrugsList.size();
    }

    @Override
    public DispensedDrugs findById(int id) {
        for(DispensedDrugs dispensedDrugs:dispensedDrugsList)
            if(dispensedDrugs.getId() == id)return dispensedDrugs;
        return null;
    }

    public boolean isEmpty() {
        if(dispensedDrugsList.isEmpty())return true;
        return false;
    }

    public boolean isNew(DispensedDrugs dispensedDrugs) {
        return dispensedDrugs.getId() == 0;

    }
    public void saveNew(DispensedDrugs dispensedDrugs){

        dispensedDrugs.setId(++idCounter);
        dispensedDrugsList.add(dispensedDrugs);

    }
    public void update(DispensedDrugs dispensedDrugs){
        deleteById(dispensedDrugs.getId());
        dispensedDrugsList.add(dispensedDrugs);
    }

    private void deleteById(int id) {
        for(DispensedDrugs dispensedDrugs: dispensedDrugsList){
            if(dispensedDrugs.getId() == id)dispensedDrugsList.remove(dispensedDrugs);
            return;
        }

    }

}
