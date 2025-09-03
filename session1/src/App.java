import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // This is a single-line comment

        /*
         * This is a multi-line comment
         * that spans multiple lines.
         * You can use comments to explain your code,
         * document your thought process, or temporarily disable code.
         */

        //  VARIABLE DECLARATION AND DATA TYPES

        String name;
        int age;
        double gwa;
        char grade;
        boolean isEnrolled;

        Scanner user_input = new Scanner(System.in);

        System.out.println("Enter your name: ");
        name = user_input.nextLine();

        System.out.println("Enter your age: ");
        age = user_input.nextInt();

        System.out.println("Enter your GWA: ");
        gwa = user_input.nextDouble();

        System.out.println("Enter your grade(A-F): ");
        grade = user_input.next().charAt(0);

        System.out.println("Are you currently enrolled? (True or False): ");
        isEnrolled = user_input.nextBoolean();

        System.out.println("STUDENT INFORMATION");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GWA: " + gwa);
        System.out.println("Grade: " + grade);
        System.out.println("Enrolled: " + isEnrolled);

        if(gwa >= 3.5 && isEnrolled){
            System.out.println("Status: Honor Student");
        }else if(gwa >= 2.0 && isEnrolled){
            System.out.println("Status: Regular Student");
        }else if(gwa < 2.0 && isEnrolled){
            System.out.println("Status: Probationary Student");
        }else{
            System.out.println("Status: Not Enrolled");
        }
    }
}
