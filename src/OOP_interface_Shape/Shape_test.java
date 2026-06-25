package OOP_interface_Shape;

import java.util.ArrayList;
public class Shape_test {

	public static void main(String[] args) {
		
		ArrayList<Shape> shapes = new ArrayList<>(); 
		
		shapes.add(new Circle("Red",5.0));
		shapes.add(new Circle("Blue",3.5));
		
		shapes.add(new Rectangle("Green",4.0,6.0));
		shapes.add(new Rectangle("Yellow",2.5,3.5));
		shapes.add(new Rectangle("Purple",4.0,6.0));
		
		System.out.println("==========Initial Shapes==========");
		printAllShapes(shapes);
		System.out.println("\n==========Resizing Rectangles==========");
		for(Shape s : shapes ) {
			if(s instanceof Resizable) {
				Rectangle rec = (Rectangle) s;
				System.out.println("\nBefore resizing: " + rec);
				rec.resize(1.5);
				System.out.println("After resizing: " + rec);
			}
		}

		System.out.println("\n==========Area Summary==========");
		printAreaSummary(shapes);
	}
	static void printAllShapes(ArrayList<Shape> shapes) {
		for(int i=0;i<shapes.size();i++) {
				System.out.println(shapes.get(i));
		}
	}
	static void printAreaSummary(ArrayList<Shape> shapes) {
		double totalArea = 0;
		for(Shape s : shapes) {
			double area = s.area();
			totalArea += area;
			System.out.printf("%s - Area: %.2f%n",
								s.getClass().getSimpleName(),area);
		}
		System.out.printf("Total Area of all shapes: %.2f%n",totalArea);
	}
}
