import java.util.Scanner;
public class UserLogin {
    public static void main(String[] args) {
      try (Scanner keyboardIn = new Scanner(System.in)) {
        String username, password;



        for (int i = 3; i > 0; i--) {
          System.out.println("Enter username:  ");
          username = keyboardIn.nextLine();
          System.out.println("Enter password:  ");
          password = keyboardIn.nextLine();
          if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login Successful.");
            break;
          } else if (i > 1) {
            System.out.println("Login Failed. You have " + (i-1) + " attempts left. Please try again.");

          } else {
            System.out.println("You have exceeded maximum of login attempts. Please try again later.");
          }
        }
      }
    }
  }