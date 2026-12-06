package ng.ourChemo.dtos.responses;


import lombok.Data;

import java.math.BigDecimal;
import java.time.YearMonth;

@Data
public class AddDrugResponse  {
    private int id;
    private String drug;
    private String brand;
    private int batchId;
    private int totalDrugsAdded;
    private int totalDrugsAvailable;
    private int quantity;
    private BigDecimal costPrice;
    private BigDecimal sellingPrice;
    private YearMonth expiryDate;


}
