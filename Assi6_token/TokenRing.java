import java.util.Scanner;

public class TokenRing{
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number of processes: ");
		int n = sc.nextInt();
		
		int token = 0;
		
		System.out.println("Token passing...");
		
		for(int i = 0; i < n;i++){
			System.out.println("Process " + token + " has token"); 
			System.out.println("Process " + token + " enter critical section"); 
			System.out.println("Process " + token + " exiting critical section\n");
			
			token = (token + 1) % n;
		}
	}
} 
