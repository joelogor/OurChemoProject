package ng.ourChemo.dtos.requests;

import lombok.Data;

@Data
public class DispenseDrugItemRequest {
    private int drugId;
    private Integer quantity;


}
