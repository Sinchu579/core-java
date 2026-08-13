class BoomerRunner{
	
	public static void main(String boom[]){

		Boomer b = new Boomer("Boomerang One");
		b.getBoomerDetails();

		Boomer b1 = new Boomer("Boomerang Two", "Blue");
		b1.getBoomerDetails();

		Boomer b2 = new Boomer("Boomerang Three", "Green", "Plastic");
		b2.getBoomerDetails();

		Boomer b3 = new Boomer("Boomerang Four", "Red", "Wood", "Round");
		b3.getBoomerDetails();

		Boomer b4 = new Boomer("Boomerang Five", "Blue", "Plastic", "Oval", "Sky");
		b4.getBoomerDetails();

		Boomer b5 = new Boomer("Boomerang Six", "Green", "Wood", "Round", "Star", "Large");
		b5.getBoomerDetails();

		Boomer b6 = new Boomer("Boomerang Seven", "Yellow", "Plastic", "Oval", "Fly", "Medium", "Sports");
		b6.getBoomerDetails();

		Boomer b7 = new Boomer("Boomerang Eight", "Red", "Wood", "Round", "Sky", "Small", "Sports", "Classic");
		b7.getBoomerDetails();

		Boomer b8 = new Boomer("Boomerang Nine", "Blue", "Plastic", "Oval", "Star", "Large", "Sports", "Modern", "300g");
		b8.getBoomerDetails();

		Boomer b9 = new Boomer("Boomerang Ten", "Green", "Wood", "Round", "Fly", "Medium", "Sports", "Simple", "200g", 500);
		b9.getBoomerDetails();

		Boomer b10 = new Boomer("Boomerang Eleven", 600);
		b10.getBoomerDetails();

		Boomer b11 = new Boomer("Boomerang Twelve", "Sky", 700);
		b11.getBoomerDetails();

		Boomer b12 = new Boomer("Boomerang Thirteen", "Orange", "Fly", 800);
		b12.getBoomerDetails();
	}
}