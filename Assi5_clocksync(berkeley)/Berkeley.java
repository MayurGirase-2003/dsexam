import java.util.Scanner;

public class Berkeley {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of clocks: ");
        int n = sc.nextInt();

        int clock[] = new int[n];

        int sum = 0;

        // input clock times
        for(int i = 0; i < n; i++) {
            System.out.print("Enter time for clock " + i + ": ");
            clock[i] = sc.nextInt();
            sum += clock[i];
        }

        // calculate average
        int avg = sum / n;

        System.out.println("\nAverage time: " + avg);

        // adjust clocks
        for(int i = 0; i < n; i++) {
            int diff = avg - clock[i];

            System.out.println(
                "Clock " + i +
                " adjusted by " + diff +
                " units"
            );
        }

        sc.close();
    }
}