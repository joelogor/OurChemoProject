package ng.ourChemo.data.models;

public class DispensedDrug {
    private int totalPrice;
    private Drug drug;
    private int quantity;
    private int id;

    public int getTotalPrice() {
        return totalPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

}
