package examstrial;

abstract class Account {
	protected String accountNumber;
	protected double balance;
		
	public Account(String accountNumber ,double initialBalance)
	{
		this.balance=initialBalance;
		this.accountNumber=accountNumber;
		if(initialBalance<=0)
		{
			System.out.println("Deposit amount must be positive");
			return;
		}
		balance=balance+initialBalance;
		System.out.println(balance);
	}
	public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited: %.2f | New Balance: %.2f%n", amount, balance);
    }
		
		boolean withdraw(double amount) {
	        if (amount <= 0) 
	        {
	            System.out.println("Withdrawal amount must be positive.");
	            return false;
	        }
	        if (amount > balance) 
	        {
	            System.out.println("Insufficient funds.");
	            return false;
	        }
	        balance -= amount;
	        System.out.printf("Withdrew:& New Balance:", amount, balance);
	        return true;
		}
				
		public double getBalance() {
	        return balance;
	    }

	    public String getAccountNumber() {
	        return accountNumber;
	    }
	public static void main(String[] args) {
		
	}

}
