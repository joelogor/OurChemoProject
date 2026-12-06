package ng.ourChemo.dtos.responses;

import lombok.Data;

@Data
public class DispenseDrugItemResponse {
    private int drugId;
    private String drugName;
    private int quantity;
    private int totalPrice;
}
