public class Student{
	public String name ;
	public String address ;
	public long contact ;
	public int rollNo ;
	public String email ;

	public Student(String name, String address ,long contact ,int rollNo ,String email){
		this.name = name ;
		this.address = address ;
		this.contact = contact ;
		this.rollNo = rollNo ;
		this.email = email ;
	}

	public void displyStudent(){
		System.out.println("\n*************Student Information*****************\n");
		System.out.println("Name :"+name );
		System.out.println("address :"+address);
		System.out.println("contact :"+contact );
		System.out.println("Roll No :"+rollNo );
		System.out.println("Email ID :"+email);
	}
}