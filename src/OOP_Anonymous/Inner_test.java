package OOP_Anonymous;

abstract class Animal{
	abstract void sound();
}





public  class Inner_test {

	public static void main(String[] args) {
		
		Animal a = new Animal() {
			@Override
			void sound() {
				System.out.println("ROAR");
			}
		};
		a.sound();
		
	}



	

}
