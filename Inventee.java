class Inventee{
	
	String name;
	String email;
	long phoneNumber;
	String location;
	
	public void printInventeeDetails(){
		System.out.println("\nfetching inventee details");
		System.out.println("Name of the inventor: " + name);
		System.out.println("Email of the inventor: " + email);
		System.out.println("Phone number: " + phoneNumber);
		System.out.println("Location: " + location);
	}
}