public class Hostel{
	public String hostelName ;
	public String address ;
	public long contact ;
	public double fee ;
	public Room room ;
	public Student student ;
	public Warden warden ;

	public Hostel(String hostelName,String address ,long contact,double fee ,Room room,Student student,Warden warden){
		this.hostelName = hostelName ;
		this.address = address ;
		this.contact = contact ;
		this.fee = fee ;
		this.room = room ;
		this.student = student ;
		this.warden = warden ; 
	}

	public void displayHostel(){
		System.out.println("\n*********************Hostel Information***************************\n");
		System.out.println("Hostel Name :"+hostelName);
		System.out.println("Address :"+address);
		System.out.println("contact :"+contact);
		System.out.println("Fee :"+fee);

		room.displayRoom() ;
		student.displyStudent() ;
		warden.displayWarden() ;
	}
}