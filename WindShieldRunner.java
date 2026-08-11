class WindShieldRunner{

	public static void main(String wind[]){

		WindShield w = new WindShield("Saint Gobain", "WS101", "Glass", "Clear", "Large", "Front", "Car", "5mm", "Curved", 8000);
		w.getWindShieldDetails();

		WindShield w1 = new WindShield("AIS", "WS202", "Glass", "Clear", "Medium", "Front", "Car", "6mm", "Curved", 9000);
		w1.getWindShieldDetails();

		WindShield w2 = new WindShield("AGC", "WS303", "Glass", "Tinted", "Large", "Front", "SUV", "6mm", "Curved", 12000);
		w2.getWindShieldDetails();

	}
}