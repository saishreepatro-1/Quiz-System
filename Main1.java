import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        if(Login.checkLogin(roll, pass)) {
            System.out.println("Login Successful!\nStarting Quiz...\n");
            int marks = Quiz.startQuiz();
            Result.saveResult(roll, marks);
        } else {
            System.out.println("Invalid Login!");
        }
    }
}
