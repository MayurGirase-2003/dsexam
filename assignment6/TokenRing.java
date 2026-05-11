import java.util.*;

public class TokenRing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Input number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        // Step 2: Initialize token (starts with process 0)
        int token = 0;

        // Step 3: Continuous token passing
        while (true) {

            // Step 4: Show current token holder
            System.out.println("\nToken is with Process " + token);

            // Step 5: Ask for Critical Section access
            System.out.print("Does Process " + token + " want to enter CS? (1/0): ");
            int choice = sc.nextInt();

            // Step 6: If yes → enter Critical Section
            if (choice == 1) {
                System.out.println("Process " + token + " is in Critical Section...");
                System.out.println("Process " + token + " exiting Critical Section...");
            }

            // Step 7: Pass token to next process (circular)
            token = (token + 1) % n;

            // Step 8: Continue or stop
            System.out.print("Continue? (1/0): ");
            int cont = sc.nextInt();

            if (cont == 0) {
                break;
            }
        }

        sc.close();
    }
}