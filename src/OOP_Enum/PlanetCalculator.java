package OOP_Enum;

public class PlanetCalculator {

	enum Planet{
		MERCURY(3.301, 2.439),
		VENUS(4.867, 6.052),
		EARTH(5.972, 6.371),
		MARS(6.417, 3.390),
		JUPITER(1.898, 6.991),
		SATURN(5.683, 5.823),
		URANUS(8.681, 2.536),
		NEPTUNE(1.024, 2.462);
	
	private final double mass;
	private final double radius;
	private static final double G = 6.67430e-11;
	Planet(double massIn10_24kg,double radiusInKm){
		this.mass = massIn10_24kg * 1e24;
		this.radius = radiusInKm * 1000;
	}
	public double surfaceGravity() {
	 return G*mass/ (radius*radius);	
	}
	public double getMass() {return mass;}
	public double getRadius() {return radius;}
	public String toString() {
		return String.format("%s: %.2f m/s²",name(),surfaceGravity());
	}
	
	
	
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		System.out.println("Surface Gravity of Planets:");
		System.out.println("===========================");
		
		for(Planet planet: Planet.values()) {
			System.out.println(planet);
		}
	}

}
