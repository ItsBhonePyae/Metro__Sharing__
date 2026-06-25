package Sapiens;

public class Student implements Person{
	
	String name;
	String email;
	char grade;
	Student(String name, String email,char grade){
		this.name= name;
		this.email = email;
		this.grade = grade;
	}
	
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	
	public char getGrade() {
		return grade;
	}
	public String getDescription() {
		return String.format("%c",getGrade())+ " grade student";
	}
}
