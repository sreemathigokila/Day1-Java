
public class BankAccount {
	private double balance;
	BankAccount(double balance){
		this.balance=balance;
	}
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("Deposited:"+amount);
	}
	public void withdraw(double amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println("Amount Withdraw Successfully");
		}
		else {
			System.out.println("Invalid Balance");
		}
	}
	public void balance() {
		System.out.println("Current Balance:"+balance);
	}
	
}
