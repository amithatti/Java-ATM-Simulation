package simulationSystem;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Account account = new Account(1000.0);
		Service service = new Service(account);
		
		while(true) {
			System.out.println("1. Check Balance");
			System.out.println("2. Deposit amount");
			System.out.println("3. withdraw amount");
			System.out.println("4. Exit");
			System.out.println("Enter your choice");
			
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1: service.checkBalance();
					break;
					
			case 2: System.out.println("Enter the amount to deposit");
					double amount = sc.nextDouble();
					service.depositAmount(amount);
					break;
					
			case 3: System.out.println("Enter the amount to withdraw");
					double withdrawAmount = sc.nextDouble();
					service.withdrwa(withdrawAmount);
					break;
					
			case 4: System.out.println("Thank you");
					return;
					
			default: System.out.println("Invalid choice");
			}
		}
		
	}
	
}
