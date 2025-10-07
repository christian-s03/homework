import java.util.Scanner;

public class Task_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("First number: ");
        int num1 = sc.nextInt();

        System.out.println("Second number: ");
        int num2 = sc.nextInt();

        System.out.println("What operator?(+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        double result;
        boolean mistake = false;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    mistake = true;
                    result = 0;
                } else {
                    result = num1 / num2;
                }
                break;
            case '%':
                if (num2 == 0) {
                    mistake = true;
                    result = 0;
                } else {
                    result = num1 % num2;
                }
                break;
            default:
                System.out.println("Wrong operator!");
                return;
        }

        if (mistake) {
            System.out.println("Can't divide by zero!");
        } else {
            System.out.println("Result is: " + result);
        }
    }
}
