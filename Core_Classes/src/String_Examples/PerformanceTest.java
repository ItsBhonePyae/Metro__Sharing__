package String_Examples;

public class PerformanceTest {

	public static void main(String[] args) {
		String s[] = new String[50];
		for(int i=0;i<s.length;i++) {
			s[i] = ("Item "+(i+1)).toString();
		}
		
		long start = System.nanoTime();
		String str = "";
		for(int i=0;i<s.length;i++) {
			str = str+""+s[i];
		}
		long end = System.nanoTime();
		System.out.println("String+=" +(end-start)+" ms");
//		System.out.println(str);
		long s1 = System.nanoTime();
		StringBuilder sb = new StringBuilder();
		for(int i=0;i<s.length;i++) {
			sb.append(s[i]);
		}
		long e1 = System.nanoTime();
		System.out.println("StringBuilder: " + (e1-s1)+" ns");
	}

}
