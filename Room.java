public class Room{

	public int roomNo ;
	public int floar ;
	public int capacity ;

	public Room(int roomNo ,int floar , int capacity){
		this.roomNo = roomNo ;
		this.floar = floar ;
		this.capacity = capacity ;
	}

	public void displayRoom(){
		System.out.println("\n*******************Room Information ***********************\n");
		System.out.println("Room No :"+roomNo);
		System.out.println("Floar :"+floar );
		System.out.println("capacity :"+capacity);

	}
}