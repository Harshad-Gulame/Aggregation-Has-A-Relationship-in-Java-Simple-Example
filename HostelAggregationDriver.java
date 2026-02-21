class HostelAggregationDriver {
	public static void main(String[] args) {
		
		
		Student stu = new Student("harshad Gulame","Pune",8806338049l,123,"harshadgulame@gmail.com");

		// stu.displyStudent() ;

		Room room = new Room(1 ,5 , 6) ;
		// room.displayRoom();

		Warden wrd = new Warden("Ramesh Kumar" ,9545154590l);

		Hostel hostel = new Hostel("Rana Hostel","Pune" ,7894561230l,50000 ,room,stu,wrd);

		hostel.displayHostel();

	}
}