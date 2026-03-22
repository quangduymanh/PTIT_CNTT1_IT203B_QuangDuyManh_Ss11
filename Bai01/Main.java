package Bai01;
import Bai01.DB.DBContext;
import Bai01.Entity.Patient;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
//PHẦN 1 - phân tích
//Việc mở connection liên tục mà không đóng sẽ gây rò rỉ tài nguyên,
//làm database bị quá tải và không tạo thêm được kết nối mới.
//Ngoài ra, connection có thể bị timeout nhưng vẫn bị sử dụng lại,
//gây lỗi "Communications link failure".
//Đối với hệ thống y tế chạy 24/7, việc này sẽ
//ảnh hưởng đến việc truy xuất hồ sơ bệnh nhân.
public class Main {
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Patient> list = new ArrayList<>();
        try {
            conn = DBContext.getConnection();
            String sql = "SELECT id, name FROM Patient";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("id"),
                        rs.getString("name")
                );
                list.add(p);
            }
            for (Patient p : list) {
                System.out.println(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }
}