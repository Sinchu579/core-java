class StampRunner{
	
	public static void main(String stamp[]){

		Stamp s = new Stamp("Office Stamp");
		s.getStampDetails();

		Stamp s1 = new Stamp("School Stamp", "Colop");
		s1.getStampDetails();

		Stamp s2 = new Stamp("Company Stamp", "Trodat", "Round");
		s2.getStampDetails();

		Stamp s3 = new Stamp("Office Stamp", "Trodat", "Round", "Medium");
		s3.getStampDetails();

		Stamp s4 = new Stamp("School Stamp", "Colop", "Square", "Small", "Plastic");
		s4.getStampDetails();

		Stamp s5 = new Stamp("Company Stamp", "Trodat", "Round", "Large", "Metal", "Black");
		s5.getStampDetails();

		Stamp s6 = new Stamp("Office Stamp", "Trodat", "Round", "Medium", "Plastic", "Black", "Office");
		s6.getStampDetails();

		Stamp s7 = new Stamp("School Stamp", "Colop", "Square", "Small", "Plastic", "Blue", "School", "Self Ink");
		s7.getStampDetails();

		Stamp s8 = new Stamp("Company Stamp", "Trodat", "Round", "Large", "Metal", "Black", "Company", "Manual", "Wood");
		s8.getStampDetails();

		Stamp s9 = new Stamp("Office Stamp", "Trodat", "Round", "Medium", "Plastic", "Black", "Office", "Self Ink", "Plastic", 500);
		s9.getStampDetails();

		Stamp s10 = new Stamp("School Stamp", 400);
		s10.getStampDetails();

		Stamp s11 = new Stamp("Company Stamp", "Trodat", 700);
		s11.getStampDetails();

		Stamp s12 = new Stamp("Office Stamp", "Office", "Self Ink", 500);
		s12.getStampDetails();
	}
}