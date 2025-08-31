import java.util.Scanner;

public class Task_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Produkt: ");
        String produkt = sc.nextLine();

        String p = switch (produkt) {

            case "żywność" -> "5%";
            case "książki" -> "8%";
            case "usługi" -> "23%";
            case "ubrania" -> "5%";
            case "elektronika" -> "23%";
            default -> "Inny";
        };
        System.out.println(p);
    }
}
