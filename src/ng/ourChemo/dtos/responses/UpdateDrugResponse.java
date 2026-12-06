package ng.ourChemo.dtos.responses;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateDrugResponse {
    private int id;
    private String name;
    private String brand;
    private BigDecimal sellingPrice;
    private int quantity;
    private String message;

}