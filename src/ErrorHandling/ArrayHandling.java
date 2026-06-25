package ErrorHandling;

import java.util.Scanner;

public class ArrayHandling {

	public static void main(String[] args) {
		int i = 0;
		try {
			int marks[] = new int[5];
			Scanner sc = new Scanner(System.in);
			for (i = 0; i < marks.length; i++) {
				System.out.print("Enter mark " + i + ":");
				marks[i] = Integer.parseInt(sc.nextLine());

			}
			for (i = -1; i < marks.length; i++) {
				System.out.println(marks[i]);
			}

		} catch (ArrayIndexOutOfBoundsException e) {

			System.out.println("Index value is out of range!" + i);
			e.printStackTrace();
		}
		catch (NumberFormatException ex) {
			
			System.out.println("Enter digit number:");
			ex.printStackTrace();
					
			
			
			
		}

	}

}
