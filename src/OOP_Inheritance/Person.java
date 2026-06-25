package OOP_Inheritance;

public class Person {
	
		private String name;
		private int age;
		private char gender;
		
		Person(String name,int age,char gender) {
			this.name = name;
			this.age = age;
			this.gender= gender;
		}
		public String getName() {
			return name;
		}
		public int getAge() {
			return age;
		}
		public char getGender() {
			return gender;
		}
		public void setName(String name) {
			this.name = name;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public void setGender(char gender) {
			this.gender = gender;
		}
		public String toString() {
			return "Name: " + String.format("%s", name)+"\nAge: "+ String.format("%d", age)+"\nGender: "+ String.format("%c", gender);
		}


	
}
