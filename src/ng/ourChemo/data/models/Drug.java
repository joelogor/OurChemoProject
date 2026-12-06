package ng.ourChemo.data.models;
import lombok.Data;


import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

@Data
public class Drug {
    private int id;
    private String name;
    private List<Batch> batches;
    private String brand;
    private  int quantity;
    private BigDecimal costPrice;
    private BigDecimal sellingPrice;
    private YearMonth expirationDate;


}

