import java.util.Scanner;

public class Task_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter password: ");
        String password = sc.nextLine();

        if (password.length() < 8) {
            System.out.println("Password should be at least 8 characters !");
        } else {

            char firstOperator = password.charAt(0);
            if (Character.isUpperCase(firstOperator)) {
                System.out.println("OK");
            } else {
                System.out.println("Password has to start with upper case letter !");
            }
        }
    }
}
