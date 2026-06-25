package Assignment1;

import java.util.Scanner;

public class project2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number :");
		int num=sc.nextInt();
		for (int i = 1; i <13; i++) {
			System.out.println(num+"*"+i+"="+num*i);
		}

	}

}
