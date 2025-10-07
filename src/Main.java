import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        TASK 1
        Scanner sc = new Scanner(System.in);

        System.out.println("How old are you ? : ");
        int age = sc.nextInt();

        System.out.println("I am " + age + " years old.");

        if (age >= 18) {
            System.out.println("You are adult");
        } else
            System.out.println("You are not adult");


    }
}