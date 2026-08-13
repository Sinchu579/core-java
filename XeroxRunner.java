class XeroxRunner{
	
	public static void main(String xerox[]){

		Xerox x = new Xerox("Canon");
		x.getXeroxDetails();

		Xerox x1 = new Xerox("HP", "H202");
		x1.getXeroxDetails();

		Xerox x2 = new Xerox("Xerox", "X303", "Grey");
		x2.getXeroxDetails();

		Xerox x3 = new Xerox("Canon", "C101", "White", "Printer");
		x3.getXeroxDetails();

		Xerox x4 = new Xerox("HP", "H202", "Black", "Printer", "25ppm");
		x4.getXeroxDetails();

		Xerox x5 = new Xerox("Xerox", "X303", "Grey", "Printer", "30ppm", "Large");
		x5.getXeroxDetails();

		Xerox x6 = new Xerox("Canon", "C101", "White", "Printer", "20ppm", "Medium", "10kg");
		x6.getXeroxDetails();

		Xerox x7 = new Xerox("HP", "H202", "Black", "Printer", "25ppm", "Large", "15kg", 700);
		x7.getXeroxDetails();

		Xerox x8 = new Xerox("Xerox", "X303", "Grey", "Printer", "30ppm", "Large", "20kg", 1000, "Laser");
		x8.getXeroxDetails();

		Xerox x9 = new Xerox("Canon", "C101", "White", "Printer", "20ppm", "Medium", "10kg", 500, "Laser", 15000);
		x9.getXeroxDetails();

		Xerox x10 = new Xerox("HP", 18000);
		x10.getXeroxDetails();

		Xerox x11 = new Xerox("Xerox", "X303", 22000);
		x11.getXeroxDetails();

		Xerox x12 = new Xerox("Canon", 500, "Laser", 15000);
		x12.getXeroxDetails();
	}
}