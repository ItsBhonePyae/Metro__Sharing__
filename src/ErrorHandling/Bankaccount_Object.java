package ErrorHandling;

public class Bankaccount_Object {

	public static void main(String[] args) {
		Bankaccount ba1= new Bankaccount("1234","BPM",100000);
		System.out.println( ba1.toString());
	
		Bankaccount ba2 = new Bankaccount();
		
		ba2.accountNumber="2345";
		ba2.accountHolderName="KKK";
		ba2.balance=100000;
		System.out.println(ba2.toString());
		ba1.deposit(300000);
		System.out.println(ba1.toString());
		ba2.withdraw(200000);
		
	
	
	
	}

}
