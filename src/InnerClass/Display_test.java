package InnerClass;

 class Od{
	private int message;
	
	Od(int message){
		this.message = message;
	}
	public void setOd(int message){
		this.message = message;
	}
	public int getOd() {
		return message;
	}
	class Id{
		private int m2 = 3;
		public int display() {
			return message + m2;
		}
	}
 
 }




public class Display_test {

	public static void main(String[] args) {
		Od o = new Od(2);
		Od.Id i = o.new Id();
		
		System.out.println(i.display());
	}

}
