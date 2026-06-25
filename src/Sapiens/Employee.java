package Sapiens;

public class Employee implements Person{
	String name;
	String email;
	String department;
	Employee(String name, String email,String department){
		this.name= name;
		this.email =email;
		this.department = department;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getDepartment() {
		return department;
	}
	public String getDescription() {
		return "Works at "+String.format("%s", getDepartment());
	}
}


