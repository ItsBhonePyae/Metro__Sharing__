package ErrorHandling;

public class Bankaccount {


		String accountNumber;
		String accountHolderName;
		double balance;
	
	
		public void deposit(double amount) {
			balance += amount;
			System.out.println("Deposit Successful!");
		
		}
		public void withdraw(double amount) {
			if(amount<=balance) {
				balance -= amount;
				System.out.println("Withdrawl Successful!");
			}
			else {
				System.out.println("Withdrawl Fail!");
			}
		
		
		}
		
		// default constructor
		Bankaccount(){}
		// three arguments constructor
		Bankaccount(String acc_num,String name,double b){
		this.accountNumber = acc_num;
		this.accountHolderName= name;
		this.balance= b;
		}
		
		public String toString() {
			return "Account Number: " + this.accountNumber+"\nHolder Name: "+this.accountHolderName+"\nCurrent Balance: "+this.balance;
		}
		
		
}
