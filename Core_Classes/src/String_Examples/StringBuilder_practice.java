package String_Examples;
import java.util.Scanner;
public class StringBuilder_practice {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter an input: ");
		String in = sc.nextLine();
		
//		StringBuilder sin = new StringBuilder(in);
		
		System.out.println("Length(): " + in.length());
		System.out.println("UpperCase(): " + in.toUpperCase());
		System.out.println("LowerCase(): " + in.toLowerCase());
		System.out.println("First character: " + in.charAt(0) + "\nLast charcter: " + in.charAt(in.length()-1));
		
		String in_replace = in.replace(" ", "");
		System.out.println("Space removed: " + in_replace);
		
		

	}

}
