package InnerClass;

import java.util.Scanner;



class Calculator{
		int n1;
		int n2;
		String op;
		Calculator(int n1,int n2,String op){
			this.n1 = n1;
			this.n2 =n2;
			this.op = op;
		}
	
		public void operator() {
			class add{
				public int add_print() {
					return(n1+n2);
				}
			}
			add	a = new add();
			
			class multiply{
				public int multiply_print() {
					return(n1*n2);
				}
			}
			multiply m = new multiply();
			
		
			class difference{
				public int difference_print() {
					return(n1-n2);
				}
			}
			difference d= new difference();
			
			
			class divide{
				public int divide_print() {
					return(n1/n2);
				}
			}
			divide dv = new divide();
			
		
			switch(Calculator.this.op){
			case "+":
				System.out.println("Ans: " + a.add_print());
				break;
			case "-":
				System.out.println("Ans: " + d.difference_print());
				break;
			case "*":
				System.out.println("Ans: " + m.multiply_print());
				break;
			case "/":
				System.out.println("Ans: " + dv.divide_print());
				break;
			default:
				throw new IllegalArgumentException();
				
			}

		}
}

public class Calculator_test {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.print("Enter first number: ");
		int num1  = sc.nextInt();
		System.out.print("Enter second: ");
		int num2 = sc.nextInt();
		sc.nextLine();
		System.out.print("Choose operator: ");
		String op = sc.nextLine();
		Calculator C = new Calculator(num1,num2,op);
		
		C.operator();

	}

}
