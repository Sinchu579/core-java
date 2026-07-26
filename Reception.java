class Reception{
	
	public static void book(String patientName, String symptom, String email, long phoneNumber){
		System.out.println("booking started");
		
		System.out.println("Patient Name is " + patientName);
		System.out.println("Symptom is " + symptom);
		System.out.println("Email Id is " + email);
		System.out.println("Phone number is " + phoneNumber);
		
		Hospital.bookAppointment(patientName, symptom);
		
		System.out.println("booking ended");	
	}
}