package Annotation;

public class Test_Deprecated extends Cat {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		Cat c = new Cat();
		
		c.makeSound();
	}

}
