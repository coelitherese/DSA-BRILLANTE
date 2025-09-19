import java.util.*;

// age checker
public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("Enter your age: ");
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        if (age < 0) {
            System.out.println("Invalid Input");
        } else if (age < 1) {
            System.out.println("Infant");
        } else if (age > 1 && age <= 12) {
            System.out.println("Child");
        } else if (age > 12 && age <= 19) {
            System.out.println("Teenager");
        } else if (age > 19 && age <= 64) {
            System.out.println("Adult");
        } else if (age >= 65) {
            System.out.println("Senior Citizen");
        } else {
            System.out.println("Invalid Input");
        }

        for (int i = 1; i <= 50; i++) {
            if (i % 10 == 5) {
                System.out.println(i + " is divisible by 5");
            } else if (i % 10 == 0) {
                System.out.println(i + " is divisible by 10");
            }
        }
    }
}