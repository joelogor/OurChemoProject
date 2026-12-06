package ng.ourChemo.dtos.responses;

import lombok.Data;

@Data
public class DeleteDrugResponse {
    private int id;
    private String name;
    private String brand;
    private String message;

}
