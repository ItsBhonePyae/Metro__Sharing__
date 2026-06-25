package OOP_Inheritance;

public class Student extends Person{

		private String idnum;
		private double gpa;
		
		Student(String name,int age,char gender,String idnum,double gpa){
			super(name,age,gender);
			this.idnum  = idnum;
			this.gpa = gpa;
		}
		public String getIdNum() {
			return idnum;
		}
		public double getGPA() {
			return gpa;
		}
		public void setIdNum(String idnum) {
			this.idnum = idnum;
		}
		public void setGPA(double gpa) {
			this.gpa = gpa;
		}
		public String toString() {
			return super.toString()+"\nID Number: "+ String.format("%s", idnum)+"\nGPA: "+String.format("%.1f", gpa);
		}
	
}
