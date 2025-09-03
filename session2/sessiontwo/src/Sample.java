import java.util.*;

public class Sample {
    static boolean isRunning = true;
    public static void main(String[] args) throws Exception {
        while(isRunning){
            // to get the returned valuye -> input
            int fetchedInput = getInput();

            switchRouter(fetchedInput);

        }
    }

// Methods / Functions
    public static int getInput(){
        Scanner user_input = new Scanner(System.in);
        int input;

        // Options / Menu / Dashboard
        System.out.println("~ DASHBOARD ~\n[01] Say Hello \n[02] Exit");


        System.out.println("Enter your choice: ");
        input = user_input.nextInt();

        return input;
    }

    public static void switchRouter(int choice){
        switch(choice){
            case 1: 
                sayHello();
                break;
            case 2:
                exitProgram();
                break;
            default:
                System.out.println("System: Invalid Input!");
        }
    }

    public static void sayHello(){
        System.out.println("Hyello!");
    }

    public static void exitProgram(){
        System.out.println("System is closing...");
        isRunning = false;
    }
}