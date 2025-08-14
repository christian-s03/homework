import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//         TASK 1
        Scanner sc = new Scanner(System.in);

        System.out.println("How old are you ? : ");
        int age = sc.nextInt();

        System.out.println("I am " + age + " years old.");

        if (age >= 18) {
            System.out.println("You are adult");
        }
        else
            System.out.println("You are not adult");

        // TASK 2

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Number: ");
//        int number = sc.nextInt();
//
//        if (number % 2 == 0) {
//            System.out.println(number + " is even");
//        }
//
//        else {
//            System.out.println(number + " is odd");
//        }

        // TASK 3

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("How old are you: ");
//        int age = sc.nextInt();
//
//        if (age < 12) {
//            System.out.println("You are a kid");
//        } else if (12 <= age && age < 18) {
//            System.out.println("You are a teenager");
//        } else if (18 <= age && age <= 64) {
//            System.out.println("You are an adult");
//        } else {
//            System.out.println("You are a senior");
//        }

        // TASK 4

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("What is the temperature: ");
//        int t = sc.nextInt();
//
//        if ( t < 0){
//            System.out.println("Frost");
//        } else if ( 0 <= t && t <= 15){
//            System.out.println("Cool");
//        } else if ( 16 <= t && t <= 25) {
//            System.out.println("Warm");
//        } else if  ( 26 <= t ) {
//            System.out.println("Hot");
//        }

        // TASK 5

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Który dzień tygodnia: ");
//        int day = sc.nextInt();
//        String dayName;
//
//        switch(day) {
//            case 1:
//            dayName = "Poniedziałek";
//
//            break;
//            case 2:
//            dayName = "Wtorek";
//
//            break;
//            case 3:
//            dayName = "Środa";
//
//            break;
//            case 4:
//            dayName = "Czwartek";
//
//            break;
//            case 5:
//            dayName = "Piątek";
//
//            break;
//            case 6:
//            dayName = "Sobota";
//
//            break;
//            case 7:
//            dayName = "Niedziela";
//
//            default:
//            dayName = "Zły dzień tygodnia";
//        }
//
//        System.out.println("Dzień Tygodnia: " + dayName);

        // TASK 6

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Który dzień tygodnia: ");
//        int day = sc.nextInt();
//
//        String dayName = switch(day) {
//
//            case 1 -> "Poniedziałek";
//            case 2 -> "Wtorek";
//            case 3 -> "Środa";
//            case 4 -> "Czwartek";
//            case 5 -> "Piątek";
//            case 6 -> "Sobota";
//            case 7 -> "Niedziela";
//            default -> "Zły dzień tygodnia";
//        };
//
//        System.out.println("Dzień Tygodnia: " + dayName);

        // TASK 7

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Age: ");
//
//        String result;
//
//        int age = sc.nextInt();
//
//        result = (age >= 18) ? "Pełnoletni" : "Niepełnoletni";
//
//        System.out.println(result);

        //   TASK 8

//       Scanner sc = new Scanner(System.in);
//
//        System.out.println("Produkt: ");
//        String produkt = sc.nextLine();
//
//        String p = switch(produkt) {
//
//            case "żywność" -> "5%";
//            case "książki" -> "8%";
//            case "usługi" -> "23%";
//            case "ubrania" -> "5%";
//            case "elektronika" -> "23%";
//            default -> "Inny";
//        };
//        System.out.println(p);

        // TASK 9

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("First number: ");
//        int num1 = sc.nextInt();
//
//        System.out.println("Second number: ");
//        int num2 = sc.nextInt();
//
//        System.out.println("What operator?(+, -, *, /, %): ");
//        char operator = sc.next().charAt(0);
//
//        double wynik;
//        boolean blad = false;
//
//        switch (operator) {
//            case '+':
//                wynik = num1 + num2;
//                break;
//            case '-':
//                wynik = num1 - num2;
//                break;
//            case '*':
//                wynik = num1 * num2;
//                break;
//            case '/':
//                if (num2 == 0) {
//                    blad = true;
//                    wynik = 0;
//                } else {
//                    wynik = num1 / num2;
//                }
//                break;
//            case '%':
//                if (num2 == 0) {
//                    blad = true;
//                    wynik = 0;
//                } else {
//                    wynik = num1 % num2;
//                }
//                break;
//            default:
//                System.out.println("Wrong operator!");
//                return;
//        }
//
//        if (blad) {
//            System.out.println("Can't divide by zero!");
//        } else {
//            System.out.println("Result is: " + wynik);
//        }

        // TASK 10

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter password: ");
//        String password = sc.nextLine();
//
//        if (password.length() < 8) {
//            System.out.println("Password should be at least 8 characters !");
//        } else {
//
//            char firstOperator = password.charAt(0);
//            if (Character.isUpperCase(firstOperator)) {
//                System.out.println("OK");
//            } else {
//                System.out.println("Password has to start with upper case letter !");
//            }
//     }

        // TASK 11

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Year: ");
//        int year = sc.nextInt();
//
//        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
//            System.out.println(year + " is a leap year");
//        } else {
//            System.out.println(year + " is not a leap year");
//        }

        // TASK 12

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Day: ");
//        int day = sc.nextInt();
//
//        System.out.println("Month: ");
//        int month = sc.nextInt();
//
//        System.out.println("Year: ");
//        int year = sc.nextInt();
//
//        boolean correctDate = true;
//
//        if (month < 1 || month > 12) {
//            correctDate = false;
//        } else {
//            int maxDays;
//
//            switch (month) {
//                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
//                    maxDays = 31;
//                    break;
//                case 4: case 6: case 9: case 11:
//                    maxDays = 30;
//                    break;
//                case 2:
//
//                    if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
//                        maxDays = 29;
//                    } else {
//                        maxDays = 28;
//                    }
//                    break;
//                    default:
//                    maxDays = 0;
//            }
//            if(day < 1 || day > maxDays ) {
//                correctDate = false;
//            }
//        }
//        if (correctDate) {
//            System.out.println("Correct date!");
//        } else {
//            System.out.println("Incorrect date!");
//        }

        // TASK 13

//        Scanner sc = new Scanner(System.in);
//        Random random = new Random();
//
//        System.out.println("Player 1 move(k = kamień, p = papier, n = nożyce ): ");
//        char player = sc.next().charAt(0);
//
//        char[] move = {'k', 'p', 'n'};
//        char bot = move[random.nextInt(move.length)];
//        System.out.println("Bot move: " + bot);
//
//
//        if (player == bot) {
//            System.out.println("Draw");
//        } else if ((player == 'k' && bot == 'n') ||
//                (player == 'p' && bot == 'k') ||
//                (player == 'n' && bot == 'p')) {
//            System.out.println("Player won!");
//        } else if ((player == 'k' && bot == 'p') ||
//                (player == 'p' && bot == 'n') ||
//                (player == 'n' && bot == 'k')) {
//            System.out.println("Bot won!");
//        } else {
//            System.out.println("Uncorrect move!");
//        }
    }
}