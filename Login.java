import java.sql.*;
import java.util.Scanner;

public class Login {
    public static boolean checkLogin(int roll, String pass) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM student WHERE roll_no=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, roll);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
}
