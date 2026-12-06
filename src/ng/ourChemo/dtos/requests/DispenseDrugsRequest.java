package ng.ourChemo.dtos.requests;

import lombok.Data;

import java.util.List;

@Data
public class DispenseDrugsRequest {
    private String dispensedBy;
    private List<DispenseDrugItemRequest> items;
}
