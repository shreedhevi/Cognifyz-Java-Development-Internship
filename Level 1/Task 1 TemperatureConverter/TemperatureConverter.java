import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temperature = sc.nextDouble();

        System.out.print("Enter unit (C/F): ");
        char unit = sc.next().charAt(0);

        if (unit == 'C' || unit == 'c') {

            double fahrenheit = (temperature * 9 / 5) + 32;
            System.out.println(temperature + "°C = " + fahrenheit + "°F");

        } else if (unit == 'F' || unit == 'f') {

            double celsius = (temperature - 32) * 5 / 9;
            System.out.println(temperature + "°F = " + celsius + "°C");

        } else {

            System.out.println("Invalid unit. Please enter C or F.");
        }

        sc.close();
    }
}