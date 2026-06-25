package OOP_Anonymous;

interface Greeting{
	void sayHello();
}
public class Greeting_test {

	public static void main(String[] args) {
		Greeting G = new Greeting() {
			public void sayHello() {
				System.out.println("Hello from anonymous class.");
			}
		};
		G.sayHello();
	}

}
