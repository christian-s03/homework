import java.util.Scanner;

public class Task_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Który dzień tygodnia: ");
        int day = sc.nextInt();

        String dayName = switch (day) {

            case 1 -> "Poniedziałek";
            case 2 -> "Wtorek";
            case 3 -> "Środa";
            case 4 -> "Czwartek";
            case 5 -> "Piątek";
            case 6 -> "Sobota";
            case 7 -> "Niedziela";
            default -> "Zły dzień tygodnia";
        };

        System.out.println("Dzień Tygodnia: " + dayName);
    }
}
