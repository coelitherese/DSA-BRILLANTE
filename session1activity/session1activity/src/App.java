import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    
    // TEMPERATURE CONVERTER
        System.out.println("Temperature Converter from Celsius to Fahrenheit");
        Scanner convert_temperature = new Scanner(System.in);

        System.out.println("Enter temperature in Celsius: ");
        double celsius = convert_temperature.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        if(fahrenheit < 80) {
            System.out.println("STATUS: Safe");
        } else if (fahrenheit > 80 && fahrenheit <= 90) {
            System.out.println("STATUS: Caution");
        } else if (fahrenheit >= 95 && fahrenheit <= 105) {
            System.out.println("STATUS: Extreme Caution");
        } else if (fahrenheit > 105 && fahrenheit <=130) {
            System.out.println("STATUS: Danger");
        }else {
            System.out.println("STATUS: Etremely Dangerous");
        }

    // AREA OF A CIRCLE
        System.out.println("\nArea of a Circle Calculator");
        Scanner area_circle = new Scanner(System.in);

        System.out.println("Enter radius of the circle: ");
        double radius = area_circle.nextDouble();

        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("Area of the circle: " + area);
    }
}
