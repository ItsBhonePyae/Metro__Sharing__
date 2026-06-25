package Sapiens;

public class EnhancedPersonViewer extends PersonViewer{
			public void view(Person p) {
				if(p instanceof Student) {
					Student s = (Student) p; 
					System.out.println("\nIt's a Student.");
					viewPerson(s);
				}
				else if(p instanceof Lecturer) {
					Lecturer l = (Lecturer) p;
					System.out.println("\nIt's a Lecturer");
					viewPerson(l);
				}
				else if(p instanceof Employee) {
					Employee e = (Employee) p;
					System.out.println("\nIt's an Employee");
					viewPerson(e);
				}
				else { 
					super.view(p);
				}
			}		
			public void viewPerson(Student s) {
				System.out.println("==========Student=========="+"\nName: " + s.getName() + "\nEmail: " + s.getEmail()+"\nGrade: " +s.getGrade() + "\n" + s.getDescription());
			}
			public void viewPerson(Lecturer l) {
				System.out.println("==========Lecturer=========="+"\nName: " + l.getName() + "\nEmail: " + l.getEmail() +"\nSubject: "+l.getSubject()+ "\n" + l.getDescription());
			}
			public void viewPerson(Employee e) {
				System.out.println("==========Employee=========="+"\nName: " + e.getName() + "\nEmail: " + e.getEmail() +"\nDepartment: "+e.getDepartment()+ "\n"+ e.getDescription());
			}
			
			public static void main(String[] args) {
			Student s = new Student("Bob","hitler69@gmail.com",'A');
			Lecturer l = new Lecturer("Chaw","trump67@gmail.com","Japanese");
			Employee e = new Employee("Ko Nay Moe","Epstein68@gmail.com","IT");

			EnhancedPersonViewer epv = new EnhancedPersonViewer();
			
			epv.view(s);
			epv.view(l);
			epv.view(e);
			}
}
