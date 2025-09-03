import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        // repetition control structure
        /*
            1. While Loop
            2. Do-While Loop
            3. For Loop
        */

        //  [SECTION] While Loop
        /*
            SYNTAX:
                while(condition){
                    // code
                    // iterator -> key to make repetition 
                }
        */
        int x = 0;
        while(x <= 3){
            System.out.println("While loop: " + x);
            x++;
        }

System.out.println(" ");

        // [SECTION] Do-While Loop
        /*
            SYNTAX:
                do{
                    // code
                    // iterator
                }while(condition):       
        */
        int y = 0;
        do{
            System.out.println("Do while: " + y);
            y++;
        }while (y <= 3);

System.out.println(" ");

        // [SECTION] For Loop
        /*
            SYNTAX:
                for(intitalization; condition; iterator){
                    // code
                }
        */
        for(int count = 0; count <=3; count++){
            System.out.println("For Loop: " + count);
        }

System.out.println(" ");

        Scanner user_input = new Scanner(System.in);
        int value;
        System.out.println("Please enter a value: ");
        value = user_input.nextInt();

        for(int i = 0; i <= value; i++){
            if (i == 27) {
                break;
            }else if( i % 2 == 0){
                continue;
            }else{
                System.out.println("Count: " + i);
            }
        }

        user_input.close();
    }
}
