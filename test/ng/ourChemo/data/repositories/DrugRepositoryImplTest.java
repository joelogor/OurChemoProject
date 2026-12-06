package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class DrugRepositoryImplTest {

    @Test
    public void createDispenseDrugsList_isEmptyTest(){
        DrugRepositoryImpl drugRepository = new DrugRepositoryImpl() {

        };
        assertTrue( drugRepository.isEmpty());
    }
    @Test
    public void newDrugRepositoryCanSaveDrug() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();

        assertEquals(drug, drugRepository.save(drug));

    }


    @Test
    public void newRepoShouldBeAbleToSaveNewDrug_CountIsOne() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());
    }
    @Test
    public void newRepoShouldBeAbleToSaveMoreThanOneNewDrugs_CountIsNumberOfNewDrugs() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        Drug drugTwo = new Drug();
        drugRepository.save(drugTwo);
        assertEquals(2, drugRepository.count());
    }

    @Test
    public void newDrugRepo_FindDrugByID_returns_Drug_countIsOne() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());

        assertEquals(drug, drugRepository.findById(1));
    }


    @Test
    public void saveTwoDrugs_findById_returnsSavedDrug() {

        DrugRepository drugRepository = new DrugRepositoryImpl();

        Drug drug = new Drug();
        drugRepository.save(drug);

        assertEquals(1, drugRepository.count());

        Drug drugTwo = new Drug();
        drugRepository.save(drugTwo);

        int id = drugTwo.getId();

        assertEquals(2, drugRepository.count());
        assertEquals(drugTwo, drugRepository.findById(id));
    }


    @Test
    public void saveSameDrugTwice_UpdatesCountIsStillOne() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());

        drugRepository.save(drug);

        assertEquals(1, drugRepository.count());
    }


    @Test
    public void saveTwoDrugs_deleteAll_findDrugReturnsNull() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());

        Drug drugTwo = new Drug();
        drugRepository.save(drugTwo);
        assertEquals(2, drugRepository.count());

        drugRepository.save(drug);
        drugRepository.deleteAll();
        assertEquals(null, drugRepository.findById(1));
        assertEquals(0, drugRepository.count());
    }

    @Test
    public void saveTwoDrug_deleteByID_findDrugReturnsNull() {
        DrugRepository drugRepository = new DrugRepositoryImpl();
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());


        int id = drug.getId();
        drugRepository.delete(drug);
        assertEquals(null, drugRepository.findById(id));
        assertEquals(0, drugRepository.count());
    }

}