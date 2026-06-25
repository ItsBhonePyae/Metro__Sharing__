package Annotation;
import java.util.ArrayList;
public class Test_SuppressWaring {
	@SuppressWarnings({"unchecked","rawtypes"})
	public static void main(String[] args) {
		ArrayList car = new ArrayList();
		car.add("Mercede");
		car.add("BMW");
		System.out.println(car);
	}
	@SuppressWarnings("unused")
	void test_unused() {
		int age = 20;
		System.out.println("Hello Java!");
	}
}