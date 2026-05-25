package examstrial;

public class SavingsAccount extends Account{
		
		    private double interestRate; // in percentage

		    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
		        super(accountNumber, initialBalance);
		        if (interestRate < 0) {
		            System.out.println("Interest rate cannot be negative.");
		       }
		        this.interestRate = interestRate;
		    }

		    // Apply interest to balance
		    public void applyInterest() {
		        double interest = balance * (interestRate / 100);
		        balance += interest;
		        System.out.printf("Interest applied: %.2f | New Balance: %.2f%n", interest, balance);
		    }
		}

	


