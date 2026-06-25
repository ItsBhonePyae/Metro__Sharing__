package Sapiens;

public class PersonViewerTest {

	public static void main(String[] args) {
		Student s = new Student("Bob","hitler69@gmail.com",'A');
		Lecturer l = new Lecturer("Chaw","trump67@gmail.com","Japanese");
		Employee e = new Employee("Ko Nay Moe","Epstein68@gmail.com","IT");
	
	PersonViewer pv = new PersonViewer();
	pv.view(s);
	pv.view(l);
	pv.view(e);
	
	}

}
