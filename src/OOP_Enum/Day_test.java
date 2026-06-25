package OOP_Enum;
import java.util.Scanner;
enum Day{
	MON("Weekday"),
	TUE("Weekday"),
	WED("Weekday"),
	THU("Weekday"),
	FRI("Weekday"),
	SAT("Weekend"),
	SUN("Weekend");

	private String des;
private Day(String des) {
	this.des = des;
}
public String getDes() {
	return des;
}

public static void check(String in) {
	for(Day da_in:Day.values()) {
		
	if(in.equalsIgnoreCase("mon")) { 
		System.out.println(Day.MON+" -> "+Day.MON.getDes());
		break;}
	
		else if(in.equalsIgnoreCase("tue")) {
		System.out.println(Day.TUE+" -> "+Day.TUE.getDes());
		break;}
	
		else if(in.equalsIgnoreCase("wed")){
		System.out.println(Day.WED+" -> "+Day.WED.getDes());
		break;}
		else if(in.equalsIgnoreCase("thu")){
	
		System.out.println(Day.THU+" -> "+Day.THU.getDes());
		break;}
		else if(in.equalsIgnoreCase("fri")){
	
		System.out.println(Day.FRI+" -> "+Day.FRI.getDes());
		break;}
		else if(in.equalsIgnoreCase("sat")){
	
		System.out.println(Day.SAT+" -> "+Day.SAT.getDes());
		break;}
		else if(in.equalsIgnoreCase("sun")){
	
		System.out.println(Day.SUN+" -> "+Day.SUN.getDes());
		break;}
		
	}
	}
	
}

public class Day_test {

	public static void main(String[] args) {
		
		Day D = Day.MON;
		System.out.println(D+" -> "+D.getDes());
		D = Day.SAT;
		System.out.println(D+" -> "+D.getDes());
	
		System.out.println();
	for(Day Da:Day.values()) {
		System.out.println(Da+" -> "+Da.getDes());
	}
	
	System.out.print("\nEnter day: ");
	Scanner sc = new Scanner(System.in);
	String in = sc.nextLine().toUpperCase();
	try {	
		Day d = Day.valueOf(in);
		System.out.println("you choose: " + d);

		
	}catch(IllegalArgumentException e) {
		System.out.println("Niga what the fk r u typing");
		
	}
	
	Day.check(in);
	}
}
