import java.util.*;

public class shoppingCart{
 public static double calculateTotal(double price1,double price2) {

return price1+price2;
}


public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.println("Enter the price of two items: ");
double Item1 = sc.nextDouble();
double Item2 = sc.nextDouble();

double Totalcoast = calculateTotal(Item1 ,Item2);

System.out.println("Total coast of two items: " + (Totalcoast));




}
}