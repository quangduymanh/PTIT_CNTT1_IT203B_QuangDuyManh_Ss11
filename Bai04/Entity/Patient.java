package Bai04.Entity;
public class Patient {

    private int id;
    private String name;
    private int age;
    private String gender;
    private String diagnosis;

    public int getId() {
        return id;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public Patient(int id, String name, int age, String gender, String diagnosis) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return "ID:" + id +"Tên:" + name + "Tuổi:" + age + "Giới tính:" + gender + "Bệnh:" + diagnosis;
    }
}