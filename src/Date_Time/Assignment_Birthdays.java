package Date_Time;

import java.util.Scanner;
import java.time.DayOfWeek;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
import java.time.Month;

public class Assignment_Birthdays {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Birthday: ");
		String bday = sc.nextLine();	
	
		LocalDate ld_bday = Dynamic_Date_parser.List_Parse_Date(bday);
		LocalDate now = LocalDate.now();
		DayOfWeek dw_bday = ld_bday.getDayOfWeek();
		long age = ChronoUnit.YEARS.between(ld_bday, now);
		LocalDate next_bday = ChronoUnit.YEARS.addTo(ld_bday, age+1);
		long days_until = ChronoUnit.DAYS.between(now, next_bday);
		
		System.out.println("Day of Week being born: " + dw_bday);
		System.out.println("Current age in years: " + age +" years old");
		System.out.println("Next birthday: " + next_bday);
		System.out.println("Days until next birthday: " + days_until + " days");
		System.out.println();
		from_scrach(bday);
		
	}
	static void from_scrach(String input) {
		LocalDate ld_bday = Dynamic_Date_parser.List_Parse_Date(input);
		LocalDate now = LocalDate.now();
		
		DayOfWeek dw_bday = ld_bday.getDayOfWeek();
	
		int age = (int)ld_bday.datesUntil(now).count()/365;
		long next_bday = ld_bday.getYear()+age+1L;
		int year = (int) next_bday;
		

		System.out.println("Day of Week being born: " + dw_bday);
		System.out.println("Current age in years: " + age +" years old");
		
		LocalDate nx;
		if(ld_bday.getMonth() == Month.FEBRUARY && !ld_bday.plusYears(age+1).isLeapYear()) {
			nx = LocalDate.of(year, ld_bday.getMonthValue(),ld_bday.getDayOfMonth()-1);
			System.out.println("Next Birthday: "+nx);
		}
		else {
			nx = LocalDate.of(year, ld_bday.getMonthValue(),ld_bday.getDayOfMonth());
			System.out.println("Next Birthday: "+nx);
		}
		long days_until = ChronoUnit.DAYS.between(now, nx);
		System.out.println("Days until next birthday: " + days_until + " days");
	}
	
}
