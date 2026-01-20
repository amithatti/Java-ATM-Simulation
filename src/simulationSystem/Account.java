package simulationSystem;

public class Account {

	private double balance;
	
	public Account(double intitalAmount) {
		this.balance = intitalAmount;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance = balance + amount;
			System.out.println(amount +" deposited successfully Available balance is: "+ balance);
		}else {
			System.out.println("Invalid deposit amount");
		}
	}
	
	public void withdraw(double amount) {
		if(amount > 0 && amount < balance) {
			balance = balance - amount;
			System.out.println(amount +"Withdraw successfully /n Available balance"+ balance);
		}else if(amount > balance){
			System.out.println("Insufficient balance");
		}else {
			System.out.println("Invalid amount");
		}
	}
	
}
