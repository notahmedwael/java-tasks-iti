import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {

        Consumer<Number[]> solver = coeffs -> {
            double a = coeffs[0].doubleValue();
            double b = coeffs[1].doubleValue();
            double c = coeffs[2].doubleValue();

            if (a == 0) {
                System.out.println("Not a quadratic equation (a != 0)");
                return;
            }

            double discriminant = (b * b) - (4 * a * c);
            System.out.println("\nDiscriminant: " + discriminant);

            if (discriminant > 0) {
                double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                System.out.println("Two Real Roots:");
                System.out.println("Root 1: " + root1);
                System.out.println("Root 2: " + root2);

            } else if (discriminant == 0) {
                double root = -b / (2 * a);
                System.out.println("One Real Repeated Root:");
                System.out.println("Root: " + root);

            } else {
                double real = -b / (2 * a);
                double imag = Math.sqrt(-discriminant) / (2 * a);
                System.out.println("No Real Roots -> Complex Numbers:");
                System.out.println("Root 1: " + real + " + " + imag + "i");
                System.out.println("Root 2: " + real + " - " + imag + "i");
            }
        };

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("======= WELCOME TO GENERIC QUADRATIC SOLVER =======");

            Number[] coeffs = new Number[3];

            try {
                System.out.print("Enter coefficient a: ");
                coeffs[0] = sc.nextDouble();

                System.out.print("Enter coefficient b: ");
                coeffs[1] = sc.nextDouble();

                System.out.print("Enter coefficient c: ");
                coeffs[2] = sc.nextDouble();

                solver.accept(coeffs);

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric values only.");
            }
        }
    }
}
