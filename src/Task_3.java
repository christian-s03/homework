import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How old are you: ");
        int age = sc.nextInt();

        if (age < 12) {
            System.out.println("You are a kid");
        } else if (12 <= age && age < 18) {
            System.out.println("You are a teenager");
        } else if (18 <= age && age <= 64) {
            System.out.println("You are an adult");
        } else {
            System.out.println("You are a senior");
        }
    }
}
