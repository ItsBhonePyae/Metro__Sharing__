package String_Examples;
import java.util.StringJoiner;
import java.util.Scanner;
import java.util.ArrayList;
public class Dynamic_String_Joiner {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ArrayList<String> str_arr = new ArrayList<>();
		/*
		while(true) {
		System.out.print("Enter a word: ");
		String in = sc.nextLine();
		StringJoiner sj = new StringJoiner(" ");
		if(in.equalsIgnoreCase("stop")) {
		break;
		}
		else{
			str_arr.add(in);
			for(String s : str_arr) {
				sj.add(s);
			}
		}
		
		System.out.println(sj);
		
		}
		*/
		StringJoiner sj1 = new StringJoiner(" ");
		
		while(true) {
			System.out.print("Enter a word: ");
			
			String word = sc.nextLine();
			
			if(word.equalsIgnoreCase("stop"))break;
			sj1.add(word);
		}
		System.out.println("Sentences: " + sj1);
		
		
	}

}
