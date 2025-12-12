import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.function.Function;

public class Main {
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=============== WELCOME TO TEMPERATURE CONVERTER PROGRAM ===============");
            System.out.print("Enter temperature in Centigrade: ");

            try {
                Double num = sc.nextDouble();

                Function<Double, Double> convert = x -> (x * 1.8) + 32;
                Double result = convert.apply(num);

                System.out.println("Temperature in Fahrenheit: " + result);

            } catch (InputMismatchException e) {
                System.out.println(e +" Invalid input! Please enter a numeric value.");
            }

        }
    }
}
