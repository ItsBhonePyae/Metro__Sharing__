package OOP_Inheritance;

public class Teacher extends Person{
	
		private String subject;
		private double salary;
		
		Teacher(String myName,int myAge,char myGender,String subject,double salary){
			super(myName,myAge,myGender);
			this.subject  = subject;
			this.salary = salary;
		}
		public String getSubject() {
			return subject;
		}
		public double getSalary() {
			return salary;
		}
		public void setSubject(String subject) {
			this.subject = subject;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public String toString() {
			return super.toString()+"	"+"\nSubject: "+String.format("%s",subject)+"\nSalary: "+String.format("%.1f", salary);
		}

	
}
