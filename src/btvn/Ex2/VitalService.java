package btvn.Ex2;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class VitalService {
    public void updateVitals(Connection conn, int patientId, double temperature, int heartRate) {
        String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, temperature);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Thanh cong");
            } else {
                System.out.println("That bai");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
