import java.util.Scanner;

public class Task_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Age: ");

        String result;

        int age = sc.nextInt();

        result = (age >= 18) ? "Pełnoletni" : "Niepełnoletni";

        System.out.println(result);
    }
}
