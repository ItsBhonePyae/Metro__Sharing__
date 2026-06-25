package InnerClass;
class Building {
	class Floor{
		int x =1;
		Floor(int x){
			this.x = x;
		}
		
		class Room {
			
			
			public void describe() {
				System.out.println("Room on floor " + x);
			}
		}
	}
}
public class Room_test {

	public static void main(String[] args) {
		Building B =new Building();
		Building.Floor F = B.new Floor(3);
		Building.Floor.Room R = F.new Room();
		
		R.describe();
	}

}
