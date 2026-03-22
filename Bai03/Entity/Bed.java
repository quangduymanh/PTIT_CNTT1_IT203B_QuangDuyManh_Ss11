package Bai03.Entity;
public class Bed {
    private int bedId;
    private String status;

    public void setBedId(int bedId) {
        this.bedId = bedId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getBedId() {
        return bedId;
    }

    public String getStatus() {
        return status;
    }

    public Bed(int bedId, String status) {
        this.bedId = bedId;
        this.status = status;
    }
}