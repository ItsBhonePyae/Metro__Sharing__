package OOP_Interface;

public class CreditCardPayment implements Payment {
	private String cardnum;
	private double amount;
	CreditCardPayment(String cardnum,double amount){
		this.cardnum = cardnum;
		this.amount  = amount;
	}
	
	public void pay() {
		System.out.println("Paid with Card." +"\nCard Number: "+maskCard(cardnum)+ "\nAmount: " + amount);
	}
	private String maskCard(String cardnum) {
		if(cardnum.length()>4) {
			return "****_****_****_"+cardnum.substring(cardnum.length()-4);
		}
		
		return cardnum;
	}
}
