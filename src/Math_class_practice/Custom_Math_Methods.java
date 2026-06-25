package Math_class_practice;
import java.util.Scanner;
public class Custom_Math_Methods {

	static boolean isEven(int n) {
		boolean status=false;
		if(n%2 ==0) {
			status = true;
		}
		
		return status;
	}
	static boolean isPrime(int n) {
		boolean status = false;
		int div =2;
		
		while(div<n) {
			if(n%div==0) {
				break;
			}
			div++;
		}
		if(n==div) {
			status = true;
		}
		else {
			status =false;
		}
			
			return status;
	}
	static int GCD(int n1,int n2) {
		while(n1%n2 !=0) {
			int ans;
			ans = n1%n2;
			n1 = n2;
			n2 = ans;
		}
		return n2;
	}
	static int Factorial(int n) {
		if (n<=1) {
			return 1;
		}
		return n*Factorial(n-1);
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		System.out.println("isEven(): " + isEven(num));
		System.out.println("isPrime(): "+ isPrime(num));
		System.out.println("Factorial(): "+ Factorial(num));
		System.out.println("Enter two number to find GCD: ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		System.out.println("GCD(): "+ GCD(num1,num2));
		sc.close();
	}

}
