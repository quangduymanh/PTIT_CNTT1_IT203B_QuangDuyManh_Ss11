package Bai02.Entity;
public class Pharmacy {
    private String medicineName;
    private int stock;

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public int getStock() {
        return stock;
    }

    public Pharmacy(String medicineName, int stock) {
        this.medicineName = medicineName;
        this.stock = stock;
    }
    @Override
    public String toString() {
        return "Thuốc: " + medicineName + ", Số lượng: " + stock;
    }
}