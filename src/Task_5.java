import java.util.Scanner;

public class Task_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Który dzień tygodnia: ");
        int day = sc.nextInt();
        String dayName;

        switch (day) {
            case 1:
                dayName = "Poniedziałek";

                break;
            case 2:
                dayName = "Wtorek";

                break;
            case 3:
                dayName = "Środa";

                break;
            case 4:
                dayName = "Czwartek";

                break;
            case 5:
                dayName = "Piątek";

                break;
            case 6:
                dayName = "Sobota";

                break;
            case 7:
                dayName = "Niedziela";

            default:
                dayName = "Zły dzień tygodnia";
        }

        System.out.println("Dzień Tygodnia: " + dayName);
    }
}
