package Math_class_practice;

import java.util.Scanner;

public class Quadratic_Equation_Solver {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a,b,c: ");
		
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		
		double D = b*b -4*a*c;
		
		if(D>0) {
		double root1 = (-b + Math.sqrt(D))/2*a;
		double root2 = (-b - Math.sqrt(D))/2*a;
		System.out.println("Two real roots: "+ root1 +" and "+ root2);
		}
		else if(D==0) {
			double root  = -b/4*a*c;
			System.out.println("One real roots: " + root);
		}
		else {
			System.out.println("No real root.");
		}
		sc.close();
	}

}
