package Bai04;

import Bai04.DB.DBContext;
import Bai04.Entity.Patient;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Main {
//    PHẦN 1 - phân tích
//    Input: ' OR '1'='1
//    SQL sau khi nối:
//    SELECT * FROM Patient WHERE name =''OR '1'='1'
//    '1'='1' luôn đúng- WHERE luôn đúng
    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<Patient> list = new ArrayList<>();
        String patientName = "' OR '1'='1";
        try {
            conn = DBContext.getConnection();
            stmt = conn.createStatement();
            patientName = patientName
                    .replace("--", "")
                    .replace(";", "")
                    .replace("'", "");
            String sql = "SELECT * FROM Patient WHERE name ='"+ patientName +"'";
            rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("diagnosis")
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
                if (stmt != null) stmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }
}