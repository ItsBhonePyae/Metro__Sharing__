package InnerClass;



public class Sum_test {
	int x = 10;
	 void sum_out(){
		int y = 20;
		class inner{
			 void sum() {
				System.out.println(x+y);
			}
		}
		inner in = new inner();
		in.sum();
	}

	public static void main(String[] args) {
		Sum_test O = new Sum_test();
		O.sum_out();
		
	}

}
