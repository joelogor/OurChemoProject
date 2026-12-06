package ng.ourChemo.dtos.requests;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateDrugRequest {
    private int id;
    private String name;
    private String brand;
    private int quantity;
    private BigDecimal sellingPrice;


}
