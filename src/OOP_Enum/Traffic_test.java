package OOP_Enum;

public class Traffic_test {

	public static String getTrafficLightAction(Traffic t) {
		switch(t) {
		case RED: return "Stop";
		case YELLOW: return "Caution";
		case GREEN: return "Go";
		default: return"";
		}
	}
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		for(Traffic t : Traffic.values()) {
		System.out.println(t+" →_→ "+getTrafficLightAction(t));
		}
	}

}
