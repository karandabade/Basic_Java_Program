
import java.util.Scanner;

public class addition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        
        System.out.println("Addition = " + (a + b));

        
        System.out.println("Subtraction = " + (a - b));

        // Multiplication
        System.out.println("Multiplication = " + (a * b));

        
       
        sc.close();
    }
}
