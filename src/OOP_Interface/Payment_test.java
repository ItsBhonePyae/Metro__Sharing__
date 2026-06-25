package OOP_Interface;

public class Payment_test {

	
	
	public static void processpay(Payment p) {
	p.pay();	
	}
	
	public static void main(String[] args) {
	
		
		
		
		
		System.out.println("==========Payment Processing System==========");
		
		CreditCardPayment Cr = new CreditCardPayment("123456789101",50000);
		CashPayment c = new CashPayment(5000);
		
		
		
		processpay(Cr);
		System.out.println();
		processpay(c);
		
		
		
		
	}

}
