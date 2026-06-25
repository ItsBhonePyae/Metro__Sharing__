package OOP_Inheritance;

public class CollegeStudent extends Student{
	
		private String major;
		private int year;
		CollegeStudent(String name,int age,char gender,String idnum,double gpa,int year,String major){
			super(name,age,gender,idnum,gpa);
			this.year = year;
			this.major = major;
		}

		public String getMajor() {
			return major;
		}
		public int getYear() {
			return year;
		}
		public void setMajor(String major) {
			this.major = major;
		}
		public void setYear(int year) {
			this.year = year;
		}
		public String toString() {
			return super.toString()+"\nYear: " +String.format("%d", year)+"\nMajor: "+ String.format("%s", major);
		}
	
}
