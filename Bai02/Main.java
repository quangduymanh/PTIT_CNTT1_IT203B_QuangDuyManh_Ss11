package Bai02;
import Bai02.DB.DBContext;
import Bai02.Entity.Pharmacy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class Main {
//    PHẦN 1 - phân tích
//    if(rs.next()) chỉ lấy 1 dòng đầu tiên nên không in được danh sách.
//    mỗi lần gọi next() con trỏ sẽ di chuyển xuống dòng tiếp theo.
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Pharmacy> list = new ArrayList<>();
        try {
            conn = DBContext.getConnection();
            String sql = "SELECT medicine_name, stock FROM Pharmacy";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Pharmacy p = new Pharmacy(
                        rs.getString("medicine_name"),
                        rs.getInt("stock")
                );
                list.add(p);
            }
            for (Pharmacy p : list) {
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