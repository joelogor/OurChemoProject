package ng.ourChemo.controllers;

import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.DispenseDrugsRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.DispenseDrugsResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;
import ng.ourChemo.services.DrugInventoryServices;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/drugs")
public class DrugInventoryController {
    private final DrugInventoryServices drugInventoryServices;

    public DrugInventoryController(DrugInventoryServices drugInventoryServices) {
        this.drugInventoryServices = drugInventoryServices;
    }

    @PostMapping
    public AddDrugResponse addDrug(@RequestBody AddDrugRequest request) {
        return drugInventoryServices.addDrug(request);
    }

    @PutMapping
    public UpdateDrugResponse updateDrug(@RequestBody UpdateDrugRequest request) {
        return drugInventoryServices.updateDrug(request);
    }

    @DeleteMapping
    public DeleteDrugResponse deleteDrug(@RequestBody DeleteDrugRequest request) {
        return drugInventoryServices.deleteDrug(request);
    }

    @PostMapping("/dispense")
    public DispenseDrugsResponse dispenseDrugs(@RequestBody DispenseDrugsRequest request) {
        return drugInventoryServices.dispenseDrugs(request);
    }
}
