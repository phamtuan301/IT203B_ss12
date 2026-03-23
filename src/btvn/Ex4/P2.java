//package btvn.Ex4;
//
//import java.sql.PreparedStatement;
//
//String sql = "INSERT INTO Results(data) VALUES(?)";
//PreparedStatement ps = conn.prepareStatement(sql);
//for (TestResult tr : list) {
//        ps.setString(1, tr.getData());
//        ps.executeUpdate();
//}