package ErrorHandling;
import java.util.Scanner;
public class Arithmetic_handling {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.print("Enter a dividend: ");
		int dividend = Integer.parseInt(sc.nextLine());
		System.out.print("Enter a divisor: ");
		int divisor = Integer.parseInt(sc.nextLine());
		System.out.println("Quotient: " + dividend/divisor );
		System.out.println("Remainder: " + dividend%divisor );
	
		}catch(ArithmeticException ex){
			System.out.println("Cannot be divided by zero.");
		
		}
		}

}
