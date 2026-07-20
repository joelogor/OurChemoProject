package ng.ourChemo.services;

import ng.ourChemo.data.models.DispensedDrugs;

import java.util.List;

public interface ChemistService {
    String addDrug(String name, String description, String brand, int price);
    void updateDrug(int id, String name, String  description, String brand, int price);
    void deleteDrug(int id);
    void dispenseDrugs(List<DispensedDrugs>dispenses);
}
