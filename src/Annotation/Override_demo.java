package Annotation;

	class Animal{
		void makeSound() {
			System.out.println("Animal Sound!");
		}
	}
	class Dog extends Animal{
		void makeSound() {
			System.out.println("Wof Wof");
		}
	}
	
	class Cat extends Animal{
		@Deprecated
		void makeSound() {
			System.out.println("Meow Meow");
		}
	}
	
public class Override_demo {

	public static void main(String[] args) {
		Animal a = new Animal();
		Dog d = new Dog();
		Cat c = new Cat();
		
		a.makeSound();
		d.makeSound();
		c.makeSound();
		
	}

}

