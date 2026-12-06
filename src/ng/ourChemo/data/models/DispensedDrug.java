package ng.ourChemo.data.models;

import lombok.Data;

@Data
public class DispensedDrug {
    private int totalPrice;
    private Drug drug;
    private int quantity;
    private int id;
    private int batchId;


}
