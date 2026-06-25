package InnerClass;
class University{
	static class Student{
		protected String name;
		protected String id;
		Student(String name,String id){
			this.name = name;
			this.id = id;
		}

		public void printInfo() {
			System.out.println("Name: " +name +"\nID: " + id);
		}
	}
}
public class Student_test {

	public static void main(String[] args) {
		University.Student U = new University.Student("Bob","ABD123");
		U.printInfo();

	}

}
