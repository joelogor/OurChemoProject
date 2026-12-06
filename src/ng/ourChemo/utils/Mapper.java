package ng.ourChemo.utils;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.Batch;
import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;

import java.util.ArrayList;

public class Mapper {

    public static User mapToUser(RegisterUserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setFullName(request.getFullName());
        return user;
    }

    public static Drug mapToDrug(AddDrugRequest request){
        Drug drug = new Drug();
        drug.setSellingPrice(request.getSellingPrice());
        drug.setExpirationDate(request.getExpirationDate());
        drug.setCostPrice(request.getCostPrice());
        drug.setBrand(request.getBrand());
        drug.setName(request.getDrugName());
        return drug;
    }

    public static AddDrugResponse mapToDrugResponse(Drug drug){
        AddDrugResponse response = new AddDrugResponse();
        response.setDrug(drug.getName());
        response.setBrand(drug.getBrand());
        response.setExpiryDate(drug.getExpirationDate());
        response.setCostPrice(drug.getCostPrice());
        response.setSellingPrice(drug.getSellingPrice());
        response.setTotalDrugsAvailable(drug.getQuantity());
        response.setId(drug.getId());
        return response;
    }

    public static void mapToUpdateDrug(UpdateDrugRequest request, Drug drug){
        drug.setName(request.getName());
        drug.setBrand(request.getBrand());
        drug.setSellingPrice(request.getSellingPrice());
        drug.setQuantity(request.getQuantity());
    }

    public static UpdateDrugResponse mapToUpdatedDrugResponse(Drug drug){
        UpdateDrugResponse response = new UpdateDrugResponse();
        response.setId(drug.getId());
        response.setBrand(drug.getBrand());
        response.setName(drug.getName());
        response.setQuantity(drug.getQuantity());
        response.setSellingPrice(drug.getSellingPrice());
        return response;
    }

}