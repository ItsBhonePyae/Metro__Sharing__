package String_Examples;
import java.util.Scanner;
import java.util.ArrayList;
public class Count_vowels_Consonants {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an input: ");
		String in = sc.nextLine().toLowerCase();
		ArrayList<Character> vowels = new ArrayList<>();
		vowels.add('a');
		vowels.add('e');
		vowels.add('i');
		vowels.add('o');
		vowels.add('u');
		
		int vowels_count = 0;
		int cosonant_count = 0;
		
		for(int i = 0;i<in.length();i++) {
		
			char ch = in.toLowerCase().charAt(i);
			
			for(int j = 0 ;j<vowels.size();j++) {
			
				if(ch ==(vowels.get(j))) {
					vowels_count++;
				
			}	
		}
		
		}
		cosonant_count = in.replaceAll(" ", "").length()-vowels_count;
		System.out.println("Vowels: " + vowels_count);
		System.out.println("Consonant: " + cosonant_count);
		
	}

}
