import java.sql.*;
import java.util.*;

public class Quiz {
    public static int startQuiz() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM question");

        Scanner sc = new Scanner(System.in);
        int marks = 0;

        while(rs.next()) {
            System.out.println(rs.getInt("q_id") + ". " + rs.getString("question_text"));
            System.out.println("1. " + rs.getString("option1"));
            System.out.println("2. " + rs.getString("option2"));
            System.out.println("3. " + rs.getString("option3"));
            System.out.println("4. " + rs.getString("option4"));

            System.out.print("Enter your answer: ");
            int ans = sc.nextInt();

            if(ans == rs.getInt("correct_option")) {
                marks++;
            }
        }
        return marks;
    }
}
