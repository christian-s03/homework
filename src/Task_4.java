import java.util.Scanner;

public class Task_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What is the temperature: ");
        int t = sc.nextInt();

        if (t < 0) {
            System.out.println("Frost");
        } else if (0 <= t && t <= 15) {
            System.out.println("Cool");
        } else if (16 <= t && t <= 25) {
            System.out.println("Warm");
        } else if (26 <= t) {
            System.out.println("Hot");
        }
    }
}
