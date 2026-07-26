class Hospital{
	
	public static void bookAppointment(String patientName, String symptom){
		System.out.println("booking appointment started");
		
		System.out.println("Patient name is " + patientName);
		System.out.println("Symptom is " + symptom);
		
		Nurse.basicCheck(patientName, symptom, true, false);
		
		System.out.println("booking appointment ended");
	}
}