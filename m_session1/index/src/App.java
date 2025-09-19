import java.util.Scanner;
import java.util.Arrays;

public class App {
    // GLOBAL VARIABLE
    static boolean isRunning = true;
    static int top = -1;
    static int [] stack = {};
    public static void main(String[] args) throws Exception {

        stack = new int[5];
        showDashboard();
    }

    // SHOW DASHBOARD
    public static void showDashboard(){
        while (isRunning) {
        System.out.println ("\n=== STACK DASHBOARD ===");
        System.out.println ("1. Peek");
        System.out.println ("2. Push");
        System.out.println ("3. Pop");
        System.out.println ("4. Top");
        System.out.println ("5. Exit"); 

        int stored_input = dashboardInput();
        switchController(stored_input);
        }
    }

    // GET USER INPUT
    public static int dashboardInput(){
        Scanner dashboard_input = new Scanner (System.in);
        int stored_input;
        System.out.print("Select an option between 1-5: ");
        stored_input = dashboard_input.nextInt();
        return stored_input;
    }

    // SWITCH CONTROLLER
    public static void switchController(int user_input){
        switch (user_input) {
            case 1:
                peek();
                break;
            case 2:
                Scanner push_input = new Scanner (System.in);
                int pushValue;
                System.out.print("Enter a value to push onto the stack: ");
                pushValue = push_input.nextInt();
                push(pushValue);
                break;
            case 3:
                pop();
                break; 
            case 4:
                top();
                break;
            case 5:
                isRunning = false;
                System.out.println("Exiting the program. Goodbye!");
                break;
            default:
                System.out.println("Invalid input. Please select a valid option.");
        }
    }

            // PEEK METHOD OR FUNCTION
            public static void peek(){
                if (top == -1){
                    System.out.println("\nRESULT FROM PEEK");
                    System.out.println("Stack is empty");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                }else{
                    System.out.println("\nRESULT FROM PEEK");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                }
            }
            
            // PUSH METHOD OR FUNCTION
            public static void push (int pushValue){
                if (isFull()){
                    System.out.println("\nRESULT FROM PUSH");
                    System.out.println("Stack Over flow. Cannot push " + pushValue + " onto the stack.");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                    return;
                } else {
                    top++;
                    stack[top] = pushValue;
                    System.out.println("\nRESULT FROM PUSH");
                    System.out.println(stack[top]+ " has been pushed onto the stack");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                }
            }

            // POP METHOD OR FUNCTION
            public static void pop (){
                if (top == -1){
                    System.out.println("\nRESULT FROM POP");
                    System.out.println("Stack Under flow. Cannot pop from an empty stack.");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                    return;
                } else {
                    System.out.println("\nRESULT FROM POP");
                    System.out.println(stack[top] + " has been popped from the stack");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                    stack[top] = 0;
                    top--;
                }
            }

            // TOP METHOD OR FUNCTION
            public static void top(){
                if (top == -1){
                    System.out.println("\nRESULT FROM TOP");
                    System.out.println("Stack is empty");
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                }else{
                    System.out.println("\nRESULT FROM TOP");
                    System.out.println("Top element is: " + stack [top]);
                    System.out.println("CURRENT STACK: " + Arrays.toString(stack));
                }
            }

            // STACK OVERFLOW
            public static boolean isFull(){
                if (top == 4){
                    return true;
                }else{
                    return false;
                }
            }

            // STACK UNDERFLOW
            public static boolean isEmpty(){
                if (top == -1){
                    return true;
                }else{
                    return false;
                }
            }
}

// code is updated hello world!