package Sapiens;

public class PersonViewer {
	public void view(Person p) {
		System.out.println("Name: " + p.getName());
		System.out.println("Email: " + p.getEmail());
		System.out.println("Description: "+ p.getDescription());
		System.out.println("--------------------");
	}
}
