package examstrial;

public class CheckingAccount extends Account{
	private double overdraftLimit;

    public CheckingAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountNumber, initialBalance);
        if (overdraftLimit < 0) {
            System.out.println("overdraft limit cannot be negative");
        }
        this.overdraftLimit = overdraftLimit;
    }
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (amount > balance + overdraftLimit) {
            System.out.println("Withdrawal exceeds overdraft limit.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrew: %.2f | New Balance: %.2f%n", amount, balance);
        return true;
    }



	public static void main(String[] args) {
		SavingsAccount savings = new SavingsAccount("SAV123", 1000, 5);
        CheckingAccount checking = new CheckingAccount("CHK456", 500, 200);
        System.out.println("=== Savings Account Operations ===");
        savings.deposit(200);
        savings.withdraw(150);
        savings.applyInterest();
        System.out.printf("Final Savings Balance: %.2f%n", savings.getBalance());

        System.out.println("\n=== Checking Account Operations ===");
        checking.deposit(300);
        checking.withdraw(900); // within overdraft
        checking.withdraw(200); // exceeds overdraft
        System.out.printf("Final Checking Balance: %.2f%n", checking.getBalance());

        
}

	
	}


