package btvn.Ex1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class P2 {

    public void check(Connection conn, String code, String pass) {
        String sql = "SELECT * FROM Doctors WHERE code = ? AND pass = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Thanh cong");
                } else {
                    System.out.println("That bai");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}