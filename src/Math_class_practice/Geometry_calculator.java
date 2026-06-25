package Math_class_practice;
import java.util.Scanner;
class Circle{
	double radius; 
	Circle(double radius){
		this.radius = radius;
	}
	double getArea() {
		return Math.round(Math.PI*radius*radius*100)/100.0;
	}
	double getCircumference() {
		return Math.round(2*Math.PI*radius*100)/100.0;
	}
}



	
public class Geometry_calculator {

	public static void main(String[] args) {
		Scanner sc=  new Scanner(System.in);
		System.out.print("Enter radius: ");
		double r = sc.nextDouble();
		Circle c = new Circle(r);
		System.out.println("Area: "+ c.getArea());
		System.out.println("Circum: "+ c.getCircumference());
	}

}
