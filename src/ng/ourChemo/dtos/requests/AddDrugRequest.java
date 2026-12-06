package ng.ourChemo.dtos.requests;

import lombok.Data;
import ng.ourChemo.data.models.Batch;

import javax.swing.plaf.basic.BasicTableHeaderUI;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;

@Data
public class AddDrugRequest {
    private String drugName;
    private String brand;
    private int batchId;
    private  int quantity;
    private BigDecimal sellingPrice;
    private BigDecimal costPrice;
    private LocalDate purchaseDate;
    private String chemistName;
    private YearMonth expirationDate;



}
