public class Warden{
	public String name ;
	public long contact ;


	public Warden(String name , long contact){
		this.name = name ;
		this.contact = contact ;
	}

	public void displayWarden(){
		System.out.println("\n*****************Warden Information**********************\n");
		System.out.println("Name :"+name);
		System.out.println("contact :"+contact);
	}
}