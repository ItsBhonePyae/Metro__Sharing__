package String_Examples;
import java.util.ArrayList;
public class Palindrome_checker {

	public static void main(String[] args) {
		ArrayList<String> or_arr = new ArrayList<>();
		or_arr.add("radar");
		or_arr.add("level");
		or_arr.add("Java");
		or_arr.add("Racecar");
		
		
		/*
		ArrayList<StringBuilder> or_arr_ab = new ArrayList<>();
		for(int i=0;i<or_arr.size();i++) {
		or_arr_ab.add(new StringBuilder(or_arr.get(i)));
		}
		*/
		for(String sb : or_arr) {
		String sb_c =new StringBuilder(sb).reverse().toString();
			
		
		
		if(sb.equalsIgnoreCase(sb_c)) {
			System.out.println(sb+" →_→ "+"Is it palindrome: "+ sb.equalsIgnoreCase(sb_c));
		}
		else {
			System.out.println(sb+" →_→ "+"Is it palindrome: " + sb.equalsIgnoreCase(sb_c));
		}
		}
		}

}
