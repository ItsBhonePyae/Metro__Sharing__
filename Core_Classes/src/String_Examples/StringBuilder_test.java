package String_Examples;

public class StringBuilder_test {

	public static void main(String[] args) {
		StringBuilder  sb = new StringBuilder("Hello");
		
		sb.append(" World");
		sb.insert(5, " Java");
		
		System.out.println(sb);
		System.out.println(sb.toString());
		
		sb.reverse();
		System.out.println(sb);
		sb.reverse();
		sb.replace(6, 10, "C#");
		System.out.println(sb);

	}

}
