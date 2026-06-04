package irfan;

public class BankAccount {
	    int accountNumber;
	    double balance;

	    static String bankName = "State Bank";

	    void display() {
	        System.out.println("Bank Name: " + bankName);
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Balance: " + balance);
	    }

	    public static void main(String[] args) {
	        BankAccount a1 = new BankAccount();
	        a1.accountNumber = 1001;
	        a1.balance = 5000;

	        BankAccount a2 = new BankAccount();
	        a2.accountNumber = 1002;
	        a2.balance = 8000;

	        a1.display();
	        a2.display();
	    }
}
