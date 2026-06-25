package ErrorHandling;
import java.util.Scanner;
public class array_index_out_of_bound {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int i=0;
		try {
		int mark[]= new int [5];
		
		for(i = 0;i<=mark.length;i++) {
			System.out.println("Enter mark: ");
			mark[i] = Integer.parseInt(sc.nextLine());
		}
		for(i= -1;i<5;i++) {
			System.out.println(mark[i]);
		}
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Index value is out of range " + i);
			e.printStackTrace();
		}catch(NumberFormatException ex) {
			System.out.println("Enter digit number: ");
			ex.printStackTrace();
		}
	}

}
