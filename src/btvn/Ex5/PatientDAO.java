package btvn.Ex5;

import java.sql.*;
import java.math.BigDecimal;

public class PatientDAO {
    public void getAll(Connection conn) throws Exception {
        String sql = "SELECT * FROM Patients";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("department")
                );
            }
        }
    }

    public void insert(Connection conn, Patient p) throws Exception {
        String sql = "INSERT INTO Patients(code, name, age, department, disease, days_admitted) VALUES(?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getCode());
            ps.setString(2, p.getName()); // ✔ hỗ trợ dấu '
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDepartment());
            ps.setString(5, p.getDisease());
            ps.setInt(6, p.getDaysAdmitted());

            ps.executeUpdate();
            System.out.println("Them thanh cong");
        }
    }

    public void updateDisease(Connection conn, int id, String disease) throws Exception {
        String sql = "UPDATE Patients SET disease = ? WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, disease);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Cap nhat thanh cong" : "Khong tim thay");
        }
    }

    public void discharge(Connection conn, int id, int days) throws Exception {
        String call = "{call CALCULATE_DISCHARGE_FEE(?, ?)}";
        try (CallableStatement cs = conn.prepareCall(call)) {
            cs.setInt(1, days);
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.execute();
            BigDecimal fee = cs.getBigDecimal(2);
            System.out.println("Vien phi: " + fee);
            String deleteSql = "DELETE FROM Patients WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }
}