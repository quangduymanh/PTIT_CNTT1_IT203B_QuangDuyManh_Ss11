package Bai06;
import Bai06.model.Appointment;
import Bai06.repository.AppointmentRepository;
import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AppointmentRepository repo = new AppointmentRepository();
        repo.addAppointment(new Appointment("Nguyen Van A", Date.valueOf("2025-03-25"), "Dr.B", "Pending"));
        repo.addAppointment(new Appointment("Tran Thi B", Date.valueOf("2025-03-26"), "Dr.C", "Done"));
        repo.addAppointment(new Appointment("Le Van C", Date.valueOf("2025-03-27"), "Dr.A", "Pending"));
        repo.addAppointment(new Appointment("Pham Thi D", Date.valueOf("2025-03-28"), "Dr.B", "Done"));
        repo.addAppointment(new Appointment("Hoang Van E", Date.valueOf("2025-03-29"), "Dr.D", "Pending"));
        List<Appointment> list = repo.getAll();
        System.out.println("Danh sách");
        for (Appointment a : list) {
            System.out.println(a.getId() + "," + a.getPatientName() + "," + a.getDoctorName());
        }
        repo.updateAppointment(new Appointment(1 , "Nguyen Van A (Updated)", Date.valueOf("2025-04-01"), "Dr.X", "Done"
        ));
        repo.deleteAppointment(3);
        System.out.println("sau khi update & delete");
        list = repo.getAll();
        for (Appointment a : list) {
            System.out.println(a.getId() + "," + a.getPatientName());
        }
    }
}