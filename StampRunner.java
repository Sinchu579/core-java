class StampRunner{

	public static void main(String stamp[]){

		Stamp s = new Stamp("Office Stamp", "Trodat", "Round", "Medium", "Plastic", "Black", "Office", "Self Ink", "Plastic", 500);
		s.getStampDetails();

		Stamp s1 = new Stamp("School Stamp", "Colop", "Square", "Small", "Plastic", "Blue", "School", "Self Ink", "Plastic", 400);
		s1.getStampDetails();

		Stamp s2 = new Stamp("Company Stamp", "Trodat", "Round", "Large", "Metal", "Black", "Company", "Manual", "Wood", 700);
		s2.getStampDetails();

	}
}