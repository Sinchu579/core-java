class SpecsRunner{

	public static void main(String specs[]){

		Specs s = new Specs("RayBan", "Black", "Metal", "Clear", "Round", "Medium", "RB101", "Metal", "Reading", 2000);
		s.getSpecsDetails();

		Specs s1 = new Specs("Titan", "Brown", "Plastic", "Blue", "Square", "Large", "T201", "Plastic", "Reading", 1500);
		s1.getSpecsDetails();

		Specs s2 = new Specs("Lenskart", "Blue", "Metal", "Clear", "Oval", "Medium", "LK301", "Metal", "Reading", 1800);
		s2.getSpecsDetails();

	}
}