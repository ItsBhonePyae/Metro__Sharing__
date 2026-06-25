package String_Examples;

public class String_test {

	public static void main(String[] args) {
		String str ="Hello Java";
		int index_str = str.indexOf("J");
		
		System.out.println("length():" + str.length());
		System.out.println("\ncharat(): "+ str.charAt(4));
		System.out.println("\nsubstring(): " + str.substring(index_str));
		System.out.println("\nsubstring(): " + str.substring(index_str,10)); //10 is the end point so it stops at there and count the one that comes before that
		System.out.println("\ntoUpperCase(): " + str.toUpperCase());
		System.out.println("\ntoLowerCase(): " + str.toLowerCase());
		
	}

}
