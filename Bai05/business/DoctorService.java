package Bai05.business;
import Bai05.dao.DoctorDAO;
import Bai05.model.Doctor;
import java.util.List;
public class DoctorService {
    private DoctorDAO dao = new DoctorDAO();
    public DoctorDAO getDao() {
        return dao;
    }
    public void setDao(DoctorDAO dao) {
        this.dao = dao;
    }
    public void showDoctors() {
        List<Doctor> list = dao.getAllDoctors();
        for (Doctor d : list) {
            System.out.println(d.getId() + "," + d.getName() + "," + d.getSpecialty());
        }
    }
    public void addDoctor(Doctor d) {
        if (dao.addDoctor(d)) {
            System.out.println("Thêm thành công");
        } else {
            System.out.println("Thêm thất bại");
        }
    }

    public void statistic() {
        dao.countBySpecialty();
    }
}