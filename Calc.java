import java.util.Scanner;

interface MathOperations {
    int square(int n);
    int cube(int n);
}

class Calculator implements MathOperations {
    public int square(int n) {
        return n * n;
    }

    public int cube(int n) {
        return n * n * n;
    }
}

public class Calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Calculator calc = new Calculator();

        System.out.println("Square = " + calc.square(num));
        System.out.println("Cube = " + calc.cube(num));
    }
}