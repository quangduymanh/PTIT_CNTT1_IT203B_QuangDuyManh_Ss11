package Bai06.repository;

import Bai06.DB.DatabaseConnection;
import Bai06.model.Appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepository {
    public void addAppointment(Appointment a) {
        String sql = "INSERT INTO appointments(patient_name, appointment_date, doctor_name, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getPatientName());
            ps.setDate(2, a.getAppointmentDate());
            ps.setString(3, a.getDoctorName());
            ps.setString(4, a.getStatus());
            ps.executeUpdate();
            System.out.println("Thêm thành công");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateAppointment(Appointment a) {
        String sql = "UPDATE appointments SET patient_name=?, appointment_date=?, doctor_name=?, status=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getPatientName());
            ps.setDate(2, a.getAppointmentDate());
            ps.setString(3, a.getDoctorName());
            ps.setString(4, a.getStatus());
            ps.setInt(5, a.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Cập nhật thành công");
            else System.out.println("Không tìm thấy ID");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id); // BẮT BUỘC phải có
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("Xóa thành công");
            else System.out.println("Không tìm thấy ID");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Appointment getById(int id) {
        String sql = "SELECT * FROM appointments WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Appointment(
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getDate("appointment_date"),
                        rs.getString("doctor_name"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public List<Appointment> getAll() {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getDate("appointment_date"),
                        rs.getString("doctor_name"),
                        rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}