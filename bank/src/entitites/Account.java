package entitites;

public class Account {
	private int numberAccount;
	private String name;
	private double balance;
	
	public Account(int numberAccount, String name, double initialDeposit) {
		super();
		this.numberAccount = numberAccount;
		this.name = name;
		deposit(initialDeposit);
	}
	
	public Account(int numberAccount, String name) {
		super();
		this.numberAccount = numberAccount;
		this.name = name;

	}

	public int getNumberAccount() {
		return numberAccount;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public void withDrawal(double amount) {
		balance -= amount + 5.0;
	}
	
	public String toString() {
		return "Account "
			+ getNumberAccount()
			+ ", Holder: "
			+ getName()
			+ ", Balance: $ "
			+ String.format("%.2f%n", balance);
	}
	
}
