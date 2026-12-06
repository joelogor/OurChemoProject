package ng.ourChemo.services;

import ng.ourChemo.data.models.Batch;
import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.*;
import ng.ourChemo.dtos.requests.*;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.DispenseDrugsResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;
import ng.ourChemo.exceptions.DrugInventoryException;
import ng.ourChemo.utils.Mapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static ng.ourChemo.utils.Mapper.*;

@Service
public class DrugInventoryServicesImpl implements DrugInventoryServices{

    private final DrugRepository drugRepository = new DrugRepositoryImpl();
    private final DispensedDrugsRepository dispensedDrugsRepository = new DispensedDrugsRepositoryImpl();

    @Override
    public AddDrugResponse addDrug(AddDrugRequest request){
        boolean isInvalidName = request.getDrugName() == null || request.getDrugName().isBlank();
        if(isInvalidName) throw new DrugInventoryException("Drug name cannot be blank");

        boolean isInvalidBrand = request.getBrand() == null || request.getBrand().isBlank();
        if(isInvalidBrand) throw new DrugInventoryException("Brand cannot be blank");

        boolean isInvalidCost = request.getCostPrice().compareTo(BigDecimal.ZERO) <= 0;
        if(isInvalidCost) throw new DrugInventoryException("Cost must be greater than zero");

        boolean isExpired = LocalDate.now().isAfter(request.getExpirationDate().atEndOfMonth());
        if(isExpired) throw new DrugInventoryException("Drugs have expired");

        boolean isValidQuantity = request.getQuantity() <= 0;
        if(isValidQuantity) throw new DrugInventoryException("Quantity must be greater than Zero");

        Drug drugToSave = Mapper.mapToDrug(request);
        Drug existingDrug = drugRepository.findByNameAndBrand(request.getDrugName(), request.getBrand());
        boolean sameDrug = existingDrug != null && existingDrug.getBrand() != null && existingDrug.getBrand().equalsIgnoreCase(request.getBrand());
        if(sameDrug) drugToSave = existingDrug;

        Batch batch = null;

        if(request.getQuantity() > 0){
            List<Batch> batches = drugToSave.getBatches();
            if(batches == null){
                batches = new ArrayList<>();
                drugToSave.setBatches(batches);
            }

            for(Batch existingBatch : batches){
                boolean sameExpiry = existingBatch.getExpirationDate().equals(request.getExpirationDate());
//                boolean sameCost = existingBatch.getCostPrice().compareTo(request.getCost()) == 0;
                if(sameExpiry){
                    batch = existingBatch;
                    break;
                }
            }

            if(batch == null){
                batch = new Batch();
                batch.setBatchId(batches.size() + 1);
                batch.setPurchaseQuantity(request.getQuantity());
                batch.setQuantityLeft(request.getQuantity());
                batch.setPurchaseDate(request.getPurchaseDate());
                batch.setExpirationDate(request.getExpirationDate());
                batch.setCostPrice(request.getCostPrice());
                batches.add(batch);
            } else {
                batch.setPurchaseQuantity(batch.getPurchaseQuantity() + request.getQuantity());
                batch.setQuantityLeft(batch.getQuantityLeft() + request.getQuantity());
            }
            drugToSave.setQuantity(drugToSave.getQuantity() + request.getQuantity());
        }
        Drug savedDrug = drugRepository.save(drugToSave);

        AddDrugResponse response = Mapper.mapToDrugResponse(savedDrug);
        if(batch != null){
            response.setBatchId(batch.getBatchId());
        }
        response.setTotalDrugsAvailable(savedDrug.getQuantity());
        response.setTotalDrugsAdded(request.getQuantity());
        return response;
    }


    @Override
    public DeleteDrugResponse deleteDrug(DeleteDrugRequest request){
        boolean isInvalidName = request.getName()== null || request.getName().isBlank();
        if(isInvalidName) throw new DrugInventoryException("Invalid Drug name");

        boolean isInvalidBrand = request.getBrand() == null || request.getBrand().isBlank();
        if(isInvalidBrand) throw new DrugInventoryException("Invalid Brand");

        request.setName(request.getName().toLowerCase());
        request.setBrand(request.getBrand().toLowerCase());

        Drug foundDrug = drugRepository.findByNameAndBrand(request.getName(), request.getBrand());
        if (foundDrug == null) throw new DrugInventoryException("Drug not found!!!");

        drugRepository.deleteById(foundDrug.getId());

        DeleteDrugResponse response = new DeleteDrugResponse();
        response.setId(foundDrug.getId());
        response.setName(foundDrug.getName());
        response.setBrand(foundDrug.getBrand());
        return response;
    }

    @Override
    public UpdateDrugResponse updateDrug(UpdateDrugRequest request){
        boolean isInvalidName = request.getName() == null || request.getName().isBlank();
        if(isInvalidName) throw new DrugInventoryException("Invalid Drug name");

        boolean isInvalidBrand = request.getBrand() == null || request.getBrand().isBlank();
        if(isInvalidBrand) throw new DrugInventoryException("Invalid Brand");

        boolean isInvalidCost = request.getSellingPrice() == null
                || request.getSellingPrice().compareTo(BigDecimal.ZERO) <= 0;
        if(isInvalidCost) throw new DrugInventoryException("Invalid price");

        boolean isInValidQuantity = request.getQuantity() <= 0;
        if(isInValidQuantity) throw new DrugInventoryException("Quantity must be greater than Zero");

        Drug foundDrug = drugRepository.findById(request.getId());
        if (foundDrug == null) throw new DrugInventoryException("Drug not found!!!");

        boolean isDuplicate = drugRepository.existsByNameAndBrandAndIdNot(
                request.getName(),
                request.getBrand(),
                request.getId()
        );

        if (isDuplicate)
            throw new DrugInventoryException("Drug already exists");

        mapToUpdateDrug(request, foundDrug);

        drugRepository.save(foundDrug);
        return mapToUpdatedDrugResponse(foundDrug);
    }

    @Override
    public DispenseDrugsResponse dispenseDrugs(DispenseDrugsRequest request){
        if(request.getItems() == null || request.getItems().isEmpty()){
            throw new DrugInventoryException("No drugs selected");
        }
        if(request.getDispensedBy() == null || request.getDispensedBy().isBlank()){
            throw new DrugInventoryException("Dispensed by cannot be blank");
        }
        DispenseDrugsResponse response = new DispenseDrugsResponse();
        response.setDispensedBy(request.getDispensedBy());
        response.setDispensedDateTime(LocalDateTime.now());

        for(DispenseDrugItemRequest item: request.getItems()){
            if(item.getQuantity() <= 0){
                throw new DrugInventoryException("Quantity must be greater than zero");
            }
            Drug drug = drugRepository.findById(item.getDrugId());
            if(drug == null){
                throw new DrugInventoryException("Drug not found");
            }
            if(item.getQuantity() > drug.getQuantity()){
                throw new DrugInventoryException("Insufficient stock");
            }

            Batch currentBatch = null;
            for(Batch batch : drug.getBatches()){
                boolean batchHasEnoughStock = batch.getQuantityLeft() >= item.getQuantity();
                if(batchHasEnoughStock){
                    if(currentBatch == null || batch.getExpirationDate().isBefore(currentBatch.getExpirationDate())){
                        currentBatch = batch;
                    }
                }
            }

            if(currentBatch == null){
                throw new DrugInventoryException("Insufficient stock");
            }
            currentBatch.setQuantityLeft(currentBatch.getQuantityLeft() - item.getQuantity());
            drug.setQuantity(drug.getQuantity() - item.getQuantity());
            drugRepository.save(drug);
        }
        return response;

    }
}
