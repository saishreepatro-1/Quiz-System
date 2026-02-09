import java.sql.*;

public class Result {
    public static void saveResult(int roll, int marks) throws Exception {
        Connection con = DBConnection.getConnection();
        String status = (marks >= 1) ? "Pass" : "Fail";

        String sql = "INSERT INTO result (roll_no, marks, result_status) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, roll);
        ps.setInt(2, marks);
        ps.setString(3, status);

        ps.executeUpdate();

        System.out.println("Your Marks: " + marks);
        System.out.println("Result: " + status);
    }
}
