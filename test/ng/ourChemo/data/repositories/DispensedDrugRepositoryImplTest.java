package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import ng.ourChemo.data.models.User;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class DispensedDrugRepositoryImplTest {


    @Test
    public void createDispenseDrugsList_isEmptyTest(){
        DispensedDrugRepositoryImpl dispensedDrugRepository = new DispensedDrugRepositoryImpl() {

        };
        assertTrue( dispensedDrugRepository.isEmpty());
    }
    @Test
    public void newDispensedDrugRepositoryCanSaveDispensedDrug() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();

        assertEquals(dispensedDrug, dispensedDrugRepository.save(dispensedDrug));

    }


    @Test
    public void newRepoShouldBeAbleToSaveNewUser_CountIsOne() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());
    }

    @Test
    public void newUserRepo_FindUserByID_returns_User_countIsOne() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());

        assertEquals(dispensedDrug, dispensedDrugRepository.findById(1));
    }


    @Test
    public void saveTwodispensedDrugRepositpry_findUserByid_returns_updatedUser() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());

        DispensedDrug dispensedDrugTwo = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrugTwo);

        int id = dispensedDrugTwo.getId();

        assertEquals(2, dispensedDrugRepository.count());
        assertEquals(dispensedDrugTwo, dispensedDrugRepository.findById(id));
    }


    @Test
    public void savesameDispensedDrugRepositoryTwice_UpdatesCountIsStillIOne() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());

        dispensedDrugRepository.save(dispensedDrug);

        assertEquals(1, dispensedDrugRepository.count());
    }


    @Test
    public void saveTwoUsers_deleteAll_findUserReturnsNull() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());

        DispensedDrug userTwo = new DispensedDrug();
        dispensedDrugRepository.save(userTwo);
        assertEquals(2, dispensedDrugRepository.count());

        dispensedDrugRepository.save(dispensedDrug);
        dispensedDrugRepository.deleteAll();
        assertEquals(null, dispensedDrugRepository.findById(1));
        assertEquals(0, dispensedDrugRepository.count());
    }

    @Test
    public void saveTwoUsers_deleteByID_findUserReturnsNull() {
        DispensedDrugRepository dispensedDrugRepository = new DispensedDrugRepositoryImpl();
        DispensedDrug dispensedDrug = new DispensedDrug();
        dispensedDrugRepository.save(dispensedDrug);
        assertEquals(1, dispensedDrugRepository.count());


        int id = dispensedDrug.getId();
        dispensedDrugRepository.delete(dispensedDrug);
        assertEquals(null, dispensedDrugRepository.findById(id));
        assertEquals(0, dispensedDrugRepository.count());
    }

}