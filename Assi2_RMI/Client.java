import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Calculator obj = (Calculator) Naming.lookup("rmi://localhost/Calc");
        Scanner sc = new Scanner(System.in);

        System.out.println("1.Add  2.Sub  3.Mul  4.Div");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (ch == 1)
            System.out.println("Result = " + obj.add(a, b));
        else if (ch == 2)
            System.out.println("Result = " + obj.sub(a, b));
        else if (ch == 3)
            System.out.println("Result = " + obj.mul(a, b));
        else if (ch == 4)
            System.out.println("Result = " + obj.div(a, b));
        else
            System.out.println("Invalid choice");

        sc.close();
    }
}
