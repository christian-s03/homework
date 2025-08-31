import java.util.Scanner;

public class Task_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Day: ");
        int day = sc.nextInt();

        System.out.println("Month: ");
        int month = sc.nextInt();

        System.out.println("Year: ");
        int year = sc.nextInt();

        boolean correctDate = true;

        if (month < 1 || month > 12) {
            correctDate = false;
        } else {
            int maxDays;

            switch (month) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    maxDays = 31;
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    maxDays = 30;
                    break;
                case 2:

                    if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                        maxDays = 29;
                    } else {
                        maxDays = 28;
                    }
                    break;
                default:
                    maxDays = 0;
            }
            if (day < 1 || day > maxDays) {
                correctDate = false;
            }
        }
        if (correctDate) {
            System.out.println("Correct date!");
        } else {
            System.out.println("Incorrect date!");
        }
    }
}
