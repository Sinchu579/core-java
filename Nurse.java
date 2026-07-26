class Nurse{
	
	public static void basicCheck(String patientName, String symptom, boolean isBP, boolean isSugar){
		System.out.println("basic check started");
		
		Doctor.treatment(patientName, symptom);
		
		System.out.println("basic check ended");
	}
}