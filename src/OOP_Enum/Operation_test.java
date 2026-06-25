package OOP_Enum;
import java.util.Scanner;
public class Operation_test {

	
		enum Operation{
			PLUS { double apply(double x, double y) {return x+y;}},
			MINUS { double apply(double x, double y) {return x-y;}},
			TIMES { double apply(double x, double y) {return x*y;}},
			DIVIDE { double apply(double x, double y) {return x/y;}};
		
			
			abstract double apply(double x,double y);
		
		public static char check_op(Operation op) {
			switch(op) {
			case PLUS: return '+';
			case MINUS: return '-';
			case TIMES: return '*';
			case DIVIDE: return '/';
			default: return 'a';
			
			}
		}
		
		
		
		
		}

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter two numbers: ");
			double a = sc.nextDouble();
			double b = sc.nextDouble();			
			
		for(Operation op : Operation.values())
			//System.out.println(op+": "+a+op.check_op(op)+b+" = "+op.apply(a,b));
			System.out.printf("%s: %.2f %s %.2f = %.2f\n",op.name(),a,op.check_op(op),b,op.apply(a, b));
		}

}
