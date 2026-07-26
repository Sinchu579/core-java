class MobileApp{
	
	public static void register(String patientName, String symptom, String email, long phoneNumber){
		System.out.println("Registration started");
		
		Reception.book(patientName, symptom, email, phoneNumber);
		
		System.out.println("Registration ended");
	}
}