import java.util.Scanner;

// Interface with square and cube methods
interface MathOperation {
    double square(double number);
    double cube(double number);
}

// Class implementing the interface
class Calculator implements MathOperation {
   
    public double square(double number) {
        return number * number;
    }
    public double cube(double number) {
        return number * number * number;
    }
}

// Main class to test Calculator
public class Calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter a number: ");
        double num = sc.nextDouble();

        System.out.println("Square: " + calc.square(num));
        System.out.println("Cube: " + calc.cube(num));

        sc.close();
    }
}