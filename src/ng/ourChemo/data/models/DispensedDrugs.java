package ng.ourChemo.data.models;

import java.time.LocalDateTime;
import java.util.List;

public class DispensedDrugs {
    public boolean getId;
    private DispensedDrug dispensedBy;
    private List<DispensedDrug> dispensedDrugsList;
    private LocalDateTime dispensedDateTime;
    private int id;

    public LocalDateTime getDispensedDateTime() {
        return dispensedDateTime;
    }

    public void setDispensedDateTime(LocalDateTime dispensedDateTime) {
        this.dispensedDateTime = dispensedDateTime;
    }

    public boolean isGetId() {
        return getId;
    }

    public void setGetId(boolean getId) {
        this.getId = getId;
    }

    public DispensedDrug getDispensedBy() {
        return dispensedBy;
    }

    public void setDispensedBy(DispensedDrug dispensedBy) {
        this.dispensedBy = dispensedBy;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


}
