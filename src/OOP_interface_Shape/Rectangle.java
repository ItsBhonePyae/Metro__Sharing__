package OOP_interface_Shape;

public class Rectangle extends Shape implements Resizable{
	
	double length;
	double width;
	
	Rectangle(){
		length = 0.0;
		width = 0.0;
	}
	Rectangle(String color,double length,double width){
		super(color);
		this.length = length;
		this.width = width;
	}
	public double perimeter() {
		return (2*length)+(2*width);
	}
	public double area() {
		return length*width;
	}
	 public void resize(double factor) {
		if(factor>0) {
			this.length *=factor;
			this.width *= factor;
			System.out.println("Resized by factor: " + factor+
						" \n→_→ New length: " + String.format(".%2f", length)+
						" \nヾ(≧▽≦*)o New width: " + String.format(".%2f", width));
		}
		else {
			System.out.println("Error: Resize factor must be positive!");
		}
	}	
	public String toString() {
			return String.format("(/≧▽≦)/Rectangle[color=%s, length=%.2f, width=%.2f, area=%.2f, perimeter=%.2f]", 
								color,length,width,area(),perimeter());
	}	
}
