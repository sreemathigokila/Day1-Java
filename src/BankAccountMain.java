
public class BankAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b=new BankAccount(5000);
		b.balance();
		b.deposit(50000);
		b.balance();
		b.withdraw(40000);
		b.balance();
	}

}
