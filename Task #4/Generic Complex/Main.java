import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Integer Complex Numbers ===");
        System.out.print("Enter C1 (real imaginary): ");
        Complex<Integer> c1_int = new Complex<>(sc.nextInt(), sc.nextInt());
        System.out.print("Enter C2 (real imaginary): ");
        Complex<Integer> c2_int = new Complex<>(sc.nextInt(), sc.nextInt());

        System.out.println("\nC1 = " + c1_int);
        System.out.println("C2 = " + c2_int);
        System.out.println("Addition: " + c1_int.add(c2_int));
        System.out.println("Subtraction: " + c1_int.sub(c2_int));
        System.out.println("Multiplication: " + c1_int.multiply(c2_int));
        System.out.println("Division: " + c1_int.divide(c2_int));

        System.out.println("\n=== Double Complex Numbers ===");
        System.out.print("Enter C3 (real imaginary): ");
        Complex<Double> c3_dbl = new Complex<>(sc.nextDouble(), sc.nextDouble());
        System.out.print("Enter C4 (real imaginary): ");
        Complex<Double> c4_dbl = new Complex<>(sc.nextDouble(), sc.nextDouble());

        System.out.println("\nC3 = " + c3_dbl);
        System.out.println("C4 = " + c4_dbl);
        System.out.println("Addition: " + c3_dbl.add(c4_dbl));
        System.out.println("Subtraction: " + c3_dbl.sub(c4_dbl));
        System.out.println("Multiplication: " + c3_dbl.multiply(c4_dbl));
        System.out.println("Division: " + c3_dbl.divide(c4_dbl));

        System.out.println("\n=== Float Complex Numbers ===");
        System.out.print("Enter C5 (real imaginary): ");
        Complex<Float> c5_flt = new Complex<>(sc.nextFloat(), sc.nextFloat());
        System.out.print("Enter C6 (real imaginary): ");
        Complex<Float> c6_flt = new Complex<>(sc.nextFloat(), sc.nextFloat());

        System.out.println("\nC5 = " + c5_flt);
        System.out.println("C6 = " + c6_flt);
        System.out.println("Addition: " + c5_flt.add(c6_flt));
        System.out.println("Subtraction: " + c5_flt.sub(c6_flt));
        System.out.println("Multiplication: " + c5_flt.multiply(c6_flt));
        System.out.println("Division: " + c5_flt.divide(c6_flt));

        sc.close();
    }
}