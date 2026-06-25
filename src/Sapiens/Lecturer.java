package Sapiens;

public class Lecturer implements Person{
	String name;
	String email;
	String subject;
	Lecturer(String name,String email,String subject){
		this.name= name;
		this.email = email;
		this.subject = subject;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	
	public String getSubject() {
		return subject;
	}
	public String getDescription() {
		return "Teaches "+String.format("%s", getSubject());
	}
}
