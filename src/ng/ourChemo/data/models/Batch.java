package ng.ourChemo.data.models;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;

@Data
public class Batch {
    private int batchId;
    private int drugId;
    private LocalDate purchaseDate;
    private  int quantityLeft;
    private int purchaseQuantity;
    private BigDecimal costPrice;

    private YearMonth expirationDate;

}
