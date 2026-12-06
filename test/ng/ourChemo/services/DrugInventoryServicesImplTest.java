package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.DispenseDrugItemRequest;
import ng.ourChemo.dtos.requests.DispenseDrugsRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.DispenseDrugsResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;
import ng.ourChemo.exceptions.DrugInventoryException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

import static org.testng.Assert.*;

public class DrugInventoryServicesImplTest {
    private DrugInventoryServices drugInventoryServices;

    @BeforeMethod
    public void setUp() {
        drugInventoryServices = new DrugInventoryServicesImpl();
    }

    @Test
    public void addDrugReturnsInventoryAndPriceDetails() {
        AddDrugRequest request = addDrugRequest("Paracetamol", "Emzor", 5);

        AddDrugResponse response = drugInventoryServices.addDrug(request);

        assertEquals(response.getDrug(), "Paracetamol");
        assertEquals(response.getBrand(), "Emzor");
        assertEquals(response.getTotalDrugsAdded(), 5);
        assertEquals(response.getTotalDrugsAvailable(), 5);
        assertEquals(response.getCostPrice(), new BigDecimal("2500"));
        assertEquals(response.getSellingPrice(), new BigDecimal("3500"));
        assertEquals(response.getExpiryDate(), request.getExpirationDate());
    }

    @Test
    public void addingSameDrugAndExpiryAccumulatesStock() {
        AddDrugRequest firstRequest = addDrugRequest("Paracetamol", "Emzor", 5);
        drugInventoryServices.addDrug(firstRequest);

        AddDrugRequest secondRequest = addDrugRequest("Paracetamol", "Emzor", 3);
        AddDrugResponse response = drugInventoryServices.addDrug(secondRequest);

        assertEquals(response.getTotalDrugsAdded(), 3);
        assertEquals(response.getTotalDrugsAvailable(), 8);
    }

    @Test
    public void addDrugRejectsExpiredStock() {
        AddDrugRequest request = addDrugRequest("Paracetamol", "Emzor", 5);
        request.setExpirationDate(YearMonth.now().minusMonths(1));

        assertThrows(DrugInventoryException.class, () -> drugInventoryServices.addDrug(request));
    }

    @Test
    public void updateDrugChangesNameBrandPriceAndQuantity() {
        AddDrugResponse added = drugInventoryServices.addDrug(addDrugRequest("Paracetamol", "Emzor", 5));

        UpdateDrugRequest request = new UpdateDrugRequest();
        request.setId(added.getId());
        request.setName("Acetaminophen");
        request.setBrand("Generic");
        request.setSellingPrice(new BigDecimal("4000"));
        request.setQuantity(7);

        UpdateDrugResponse response = drugInventoryServices.updateDrug(request);

        assertEquals(response.getId(), added.getId());
        assertEquals(response.getName(), "Acetaminophen");
        assertEquals(response.getBrand(), "Generic");
        assertEquals(response.getSellingPrice(), new BigDecimal("4000"));
        assertEquals(response.getQuantity(), 7);
    }

    @Test
    public void updateDrugRejectsUnknownId() {
        UpdateDrugRequest request = new UpdateDrugRequest();
        request.setId(999);
        request.setName("Paracetamol");
        request.setBrand("Emzor");
        request.setSellingPrice(new BigDecimal("3500"));
        request.setQuantity(5);

        assertThrows(DrugInventoryException.class, () -> drugInventoryServices.updateDrug(request));
    }

    @Test
    public void deleteDrugRemovesMatchingInventory() {
        drugInventoryServices.addDrug(addDrugRequest("paracetamol", "emzor", 5));

        DeleteDrugRequest request = new DeleteDrugRequest();
        request.setName("paracetamol");
        request.setBrand("emzor");

        DeleteDrugResponse response = drugInventoryServices.deleteDrug(request);

        assertEquals(response.getName(), "paracetamol");
        assertEquals(response.getBrand(), "emzor");
        assertThrows(DrugInventoryException.class, () -> drugInventoryServices.deleteDrug(request));
    }

    @Test
    public void dispenseRejectsEmptyItemList() {
        DispenseDrugsRequest request = new DispenseDrugsRequest();
        request.setDispensedBy("Joel");
        request.setItems(List.of());

        assertThrows(DrugInventoryException.class, () -> drugInventoryServices.dispenseDrugs(request));
    }

    @Test
    public void dispenseRejectsQuantityGreaterThanAvailableStock() {
        AddDrugResponse added = drugInventoryServices.addDrug(addDrugRequest("Paracetamol", "Emzor", 1));
        DispenseDrugsRequest request = dispenseRequest(added.getId(), 2);

        assertThrows(DrugInventoryException.class, () -> drugInventoryServices.dispenseDrugs(request));
    }

    @Test
    public void dispenseReturnsDispensingDetails() {
        AddDrugResponse added = drugInventoryServices.addDrug(addDrugRequest("Paracetamol", "Emzor", 5));

        DispenseDrugsResponse response = drugInventoryServices.dispenseDrugs(dispenseRequest(added.getId(), 2));

        assertEquals(response.getDispensedBy(), "Joel");
        assertNotNull(response.getDispensedDateTime());
    }

    private AddDrugRequest addDrugRequest(String name, String brand, int quantity) {
        AddDrugRequest request = new AddDrugRequest();
        request.setDrugName(name);
        request.setBrand(brand);
        request.setQuantity(quantity);
        request.setCostPrice(new BigDecimal("2500"));
        request.setSellingPrice(new BigDecimal("3500"));
        request.setPurchaseDate(LocalDate.now());
        request.setExpirationDate(YearMonth.now().plusMonths(3));
        request.setChemistName("Joel");
        return request;
    }

    private DispenseDrugsRequest dispenseRequest(int drugId, int quantity) {
        DispenseDrugItemRequest item = new DispenseDrugItemRequest();
        item.setDrugId(drugId);
        item.setQuantity(quantity);

        DispenseDrugsRequest request = new DispenseDrugsRequest();
        request.setDispensedBy("Joel");
        request.setItems(List.of(item));
        return request;
    }
}
