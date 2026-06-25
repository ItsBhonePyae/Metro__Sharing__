package OOP_Interface;

public class CashPayment implements Payment{
	double amount;
	CashPayment(double amount){
		this.amount = amount;
	}
	public void pay() {
		System.out.println("Paid with cash." + "\nAmount: " + amount);
	}
}
