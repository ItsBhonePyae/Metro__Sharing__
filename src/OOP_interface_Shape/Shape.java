package OOP_interface_Shape;

public abstract class Shape {
	String color;
	Shape(){
		color = "";
	}
	Shape(String color){
		this.color = color;
	}
	abstract public double area();
	abstract public double perimeter();

	
}
