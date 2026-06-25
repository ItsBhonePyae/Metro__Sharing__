package OOP_Enum;

enum Season{
	SPRING,
	SUMMER,
	AUTUMN,
	WINTER;

	public static String getSeasonMessage(Season s) {
		switch(s) {
		case SPRING:
			return "Flowers bloom";
		
		case SUMMER:
			return "Hot and sunny";
			
		case AUTUMN:
			return "Leaves fall";
		case WINTER:
			return "Cold and snow";
		default :
			return "The fk is that.";
			
		}
	
	
	}





}







public class Season_test {

	public static void main(String[] args) {
		for(Season s : Season.values()) {
			System.out.printf("Season name: %s, position (ordinal): %d%n",
								s.name(),s.ordinal());
		}
			
			System.out.println(Season.getSeasonMessage(Season.AUTUMN));
				
			
	}

}
