import java.util.*;

class Bully {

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

        // Step 3: Initiator process
        System.out.print("Enter process that detects failure: ");
        int initiator = sc.nextInt();

        // Step 4: Election process
        int leader = initiator;

        for (int i = 0; i < n; i++) {
            if (process[i] > leader) {
                System.out.println("Process " + process[i] + " responds");
                leader = process[i];
            }
        }

        // Step 5: Final leader
        System.out.println("New Leader is: " + leader);

        sc.close();
    }
}