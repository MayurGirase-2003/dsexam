import java.util.*;

public class Berkeley {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Input number of nodes
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        // Step 2: Store time of each node
        int[] time = new int[n];
        int sum = 0;

        // Step 3: Input time values
        for (int i = 0; i < n; i++) {
            System.out.print("Enter time for node " + i + ": ");
            time[i] = sc.nextInt();
            sum += time[i];
        }

        // Step 4: Calculate average time
        int avg = sum / n;
        System.out.println("\nAverage time = " + avg);

        // Step 5: Calculate adjustments
        System.out.println("\nTime adjustments:");
        for (int i = 0; i < n; i++) {
            int diff = avg - time[i];
            System.out.println("Node " + i + " adjust by: " + diff);
            time[i] += diff;
        }

        // Step 6: Display synchronized times
        System.out.println("\nSynchronized times:");
        for (int i = 0; i < n; i++) {
            System.out.println("Node " + i + ": " + time[i]);
        }

        sc.close();
    }
}
