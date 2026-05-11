import java.util.*;

class Ring {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Input number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Step 2: Input process IDs
        int[] process = new int[n];
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            process[i] = sc.nextInt();
        }

        // Step 3: Initiator index
        System.out.print("Enter initiator index: ");
        int initiator = sc.nextInt();

        // Step 4: Election starts
        int max = process[initiator];

        System.out.print("Election message: " + process[initiator]);

        int i = (initiator + 1) % n;

        // Step 5: Pass message in ring
        while (i != initiator) {

            System.out.print(" -> " + process[i]);

            if (process[i] > max) {
                max = process[i];
            }

            i = (i + 1) % n;
        }

        // Step 6: Final leader
        System.out.println("\nNew Leader is: " + max);

        sc.close();
    }
}
