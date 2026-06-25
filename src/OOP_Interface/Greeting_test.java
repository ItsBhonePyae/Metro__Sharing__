package OOP_Interface;
import java.util.Scanner;
interface Greeting{
	public void greet();
}
class MyanGreeting implements Greeting{
	public void greet() {
		System.out.println("Min Ga Lar Par Taw Thar Tway.");
	}
}
class ShanGreeting implements Greeting{
	public void greet() {
		System.out.println("Mai Soon Kha.");
	}
}

public class Greeting_test {

	public static void main(String[] args) {
		String ins = "What is yout chosen language.";
		Greeting greeting = null;
	
	Scanner sc = new Scanner(System.in);
	System.out.println(ins);
		String in = sc.nextLine();
		if(in.equalsIgnoreCase("myanmar")) {
			greeting  = new MyanGreeting();
		}
		else if(in.equalsIgnoreCase("shan")) {
			greeting = new ShanGreeting();
		}
		else {
			System.out.println(ins);
		}
		sc.close();
		greeting.greet();
	
	}

}
