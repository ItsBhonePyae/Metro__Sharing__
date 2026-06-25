package String_Examples;
import java.util.StringJoiner;
public class CSV_generator {

	public static void main(String[] args) {
		String[] fruits= {"Apple","Banana","Cherry","Date","Elderberry"};

		StringJoiner sj = new StringJoiner(",");
		for(String f : fruits) {
			sj.add(f);
		}
		System.out.println("CSV format: "+ sj);
		
		StringJoiner sj1 = new StringJoiner("|","[","]");
		for(String f: fruits) {
			sj1.add(f);
		}
		System.out.println("Formatted: " + sj1);
		
	}

}
