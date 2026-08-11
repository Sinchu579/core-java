class XeroxRunner{

	public static void main(String xerox[]){

		Xerox x = new Xerox("Canon", "C101", "White", "Printer", "20ppm", "Medium", "10kg", 500, "Laser", 15000);
		x.getXeroxDetails();

		Xerox x1 = new Xerox("HP", "H202", "Black", "Printer", "25ppm", "Large", "15kg", 700, "Laser", 18000);
		x1.getXeroxDetails();

		Xerox x2 = new Xerox("Xerox", "X303", "Grey", "Printer", "30ppm", "Large", "20kg", 1000, "Laser", 22000);
		x2.getXeroxDetails();

	}
}