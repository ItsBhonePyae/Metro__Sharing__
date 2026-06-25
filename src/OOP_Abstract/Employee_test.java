package OOP_Abstract;

abstract class Employee{
	
	String name;
	String id;
	Employee(String name,String id){
		this.name= name;
		this.id =id;
	}
	public abstract double calculateSalary();	
	public void display(Employee E) {
		if(E instanceof Fulltime) {
			System.out.println("Name: " +name+ "\nID: " + id +"\nFull Time Salary: " +calculateSalary());
		}
		else if(E instanceof Parttime) {
		System.out.println("Name: " +name+ "\nID: " + id +"\nPart Time Salary: " +calculateSalary());
		}
		}

}
class Fulltime extends Employee{
	private double salary;
	Fulltime F;
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public double getSalary() {
		return salary;
	}
	Fulltime(String name,String id,double salary){
		super(name,id);
		this.salary = salary;
		
	}

	public double calculateSalary(){
		
		return getSalary();
		
	}
	public void display(Fulltime F) {
		super.display(F);
	}

}



class Parttime extends Employee{
	double hw;
	Parttime P;
	Parttime(String name,String id,double hw){
		super(name,id);
		this.hw = hw;
		
	}
	double hourlyrate = 5000;
	public double calculateSalary(){
		return(hw*hourlyrate);
	}
	public void display(Parttime P ) {
		super.display(P);
	}
}


public class Employee_test {

	public static void main(String[] args) {
		Employee[] employees = { 
		new Fulltime("Bob", "1234abcd",500000),
		new Parttime("Alice","xyz567",6),
		new Fulltime("Hitler","hijk91011",600000)
		};
		
	
		
		for(Employee emp:employees) {
			emp.display(emp);
		}
	}

}
