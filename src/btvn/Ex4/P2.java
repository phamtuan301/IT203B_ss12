package btvn.Ex4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
public class P2 {
    public void insertResults(Connection conn, List<TestResult> list) throws Exception {
        String sql = "INSERT INTO Results(data) VALUES(?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        for (TestResult tr : list) {
            ps.setString(1, tr.getData());
            ps.addBatch();
        }
        ps.executeBatch();
    }
}