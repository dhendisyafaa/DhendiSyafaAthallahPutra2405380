import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Sistem Persamaan:");
        System.out.println("ax + by = e");
        System.out.println("cx + dy = f");

        System.out.print("Masukkan nilai a: ");
        double a = input.nextDouble();

        System.out.print("Masukkan nilai b: ");
        double b = input.nextDouble();

        System.out.print("Masukkan nilai c: ");
        double c = input.nextDouble();

        System.out.print("Masukkan nilai d: ");
        double d = input.nextDouble();

        System.out.print("Masukkan nilai e: ");
        double e = input.nextDouble();

        System.out.print("Masukkan nilai f: ");
        double f = input.nextDouble();

        LinearEquation equation = new LinearEquation(a, b, c, d, e, f);

        if (equation.isSolvable()) {
            System.out.println("Persamaan memiliki solusi:");
            System.out.println("x = " + equation.getX());
            System.out.println("y = " + equation.getY());
        } else {
            System.out.println("Persamaan tidak memiliki solusi, karena ad - bc = 0)");
        }
    }
}