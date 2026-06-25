package OOP_interface_Shape;

public class Circle extends Shape{
	
	double r;
	
	Circle(){
		r = 0.0;
	}
	
	Circle(String color,double radius){
		super(color);
		this.r = radius;
	}
	
	public double perimeter() {
		return 2*Math.PI*r;
	}
	public double area() {
		return Math.PI*r*r;
	}
	public String toString() {
		return String.format("(❁´◡`❁)Circle[color=%s, radius=%.2f, area=%.2f, perimeter=%.2f]", 
				color,r,area(),perimeter());
	}
	
	
}
