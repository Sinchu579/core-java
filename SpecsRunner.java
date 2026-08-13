class SpecsRunner{
	
	public static void main(String specs[]){

		Specs s = new Specs("RayBan");
		s.getSpecsDetails();

		Specs s1 = new Specs("Titan", "Brown");
		s1.getSpecsDetails();

		Specs s2 = new Specs("Lenskart", "Blue", "Metal");
		s2.getSpecsDetails();

		Specs s3 = new Specs("RayBan", "Black", "Metal", "Clear");
		s3.getSpecsDetails();

		Specs s4 = new Specs("Titan", "Brown", "Plastic", "Blue", "Square");
		s4.getSpecsDetails();

		Specs s5 = new Specs("Lenskart", "Blue", "Metal", "Clear", "Oval", "Medium");
		s5.getSpecsDetails();

		Specs s6 = new Specs("RayBan", "Black", "Metal", "Clear", "Round", "Medium", "RB101");
		s6.getSpecsDetails();

		Specs s7 = new Specs("Titan", "Brown", "Plastic", "Blue", "Square", "Large", "T201", "Plastic");
		s7.getSpecsDetails();

		Specs s8 = new Specs("Lenskart", "Blue", "Metal", "Clear", "Oval", "Medium", "LK301", "Metal", "Reading");
		s8.getSpecsDetails();

		Specs s9 = new Specs("RayBan", "Black", "Metal", "Clear", "Round", "Medium", "RB101", "Metal", "Reading", 2000);
		s9.getSpecsDetails();

		Specs s10 = new Specs("Titan", 1500);
		s10.getSpecsDetails();

		Specs s11 = new Specs("Lenskart", "LK301", 1800);
		s11.getSpecsDetails();

		Specs s12 = new Specs("RayBan", "Clear", "Reading", 2000);
		s12.getSpecsDetails();
	}
}