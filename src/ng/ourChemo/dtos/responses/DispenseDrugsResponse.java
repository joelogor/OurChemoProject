package ng.ourChemo.dtos.responses;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class DispenseDrugsResponse {
    private int id;
    private String dispensedBy;
    private LocalDateTime dispensedDateTime;
    private List<DispenseDrugItemResponse> drugs;
    private int grandTotal;

    private String message;
}
