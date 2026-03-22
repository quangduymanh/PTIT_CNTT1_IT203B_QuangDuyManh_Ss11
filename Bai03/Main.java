package Bai03;

import Bai03.DB.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class Main {
//    PHẦN 1 - phân tích
//    executeUpdate() trả về số dòng bị ảnh hưởng,
//    nếu = 0 nghĩa là không có giường nào được cập nhật.
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;
        int inputId = 1;
        try {
            conn = DBContext.getConnection();
            String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, "Occupied");
            ps.setInt(2, inputId);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Cập nhật thành công");
            } else {
                System.out.println("Lỗi: Mã giường không tồn tại");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }
}