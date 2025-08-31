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

        double wynik;
        boolean blad = false;

        switch (operator) {
            case '+':
                wynik = num1 + num2;
                break;
            case '-':
                wynik = num1 - num2;
                break;
            case '*':
                wynik = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    blad = true;
                    wynik = 0;
                } else {
                    wynik = num1 / num2;
                }
                break;
            case '%':
                if (num2 == 0) {
                    blad = true;
                    wynik = 0;
                } else {
                    wynik = num1 % num2;
                }
                break;
            default:
                System.out.println("Wrong operator!");
                return;
        }

        if (blad) {
            System.out.println("Can't divide by zero!");
        } else {
            System.out.println("Result is: " + wynik);
        }
    }
}
