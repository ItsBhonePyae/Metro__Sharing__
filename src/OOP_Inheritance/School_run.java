package OOP_Inheritance;

public class School_run {

	public static void main(String[] args) {
		Person bob = new Person("Coach Bob",27,'M');
		Student lynne = new Student("Lynne Brooke", 16, 'F', "HS95129", 3.5);
		Teacher mrJava = new Teacher("Duke Java", 34, 'M', "Computer Science", 50000);
		CollegeStudent ima = new CollegeStudent("Ima Frosh", 18, 'F', "UCB123",4.0, 1, "English");
		
		System.out.println(bob);
		System.out.println("\n"+lynne);
		System.out.println("\n"+mrJava);
		System.out.println("\n"+ima);
	}

}
