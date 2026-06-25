package String_Examples;
import java.util.StringJoiner;
public class StringJoinerDemo {
	public static void main(String[] args) {
		StringJoiner sj = new StringJoiner(",");
		sj.add("Apple").add("Orange").add("Mango");
		System.out.println(sj);
		StringJoiner sj1 = new StringJoiner("|","[","]");
		sj1.add("Red").add("Green").add("Blue");
		System.out.println(sj1);
	}
}
