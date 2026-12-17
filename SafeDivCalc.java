import java.util.Scanner;

public class SafeDivCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            int result = a / b;
            System.out.println("Result = " + result);
        } catch (Exception e) {
            System.out.println("Error: Cannot divide by zero!");
        }

        System.out.println("Program finished");
    }
}