package btvn.Ex3;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class P2 {
    public void getSurgeryFee(Connection conn, int surgeryId) {
        String sql = "{call GET_SURGERY_FEE(?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, surgeryId);

            cstmt.registerOutParameter(2, Types.DOUBLE);

            cstmt.execute();

            double cost = cstmt.getDouble(2);

            System.out.println("Chi phi: " + cost);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
