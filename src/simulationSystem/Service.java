package simulationSystem;

public class Service {

	private Account account;
	
	public Service(Account account) {
		this.account = account;
	}
	
	public void checkBalance() {
		System.out.println("Available balance is: "+ account.getBalance());
	}
	
	public void depositAmount(double amount) {
		account.deposit(amount);
	}
	
	public void withdrwa(double amount) {
		account.withdraw(amount);
	}
}
