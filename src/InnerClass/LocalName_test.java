package InnerClass;


class Outer{
	String name = "OuterName";
	
		public void Outer_print() {
			String name1 = "InnerName";
			class Inner{
			
				public void Inner_print() {
					System.out.println("Outer: " + Outer.this.name+"\nInner: "+ name1);
				}
		}
			Inner in = new Inner();
			in.Inner_print();
		}
}

public class LocalName_test {

	public static void main(String[] args) {
		new Outer().Outer_print();
		

	}

}
