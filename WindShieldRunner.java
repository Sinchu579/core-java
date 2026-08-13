class WindShieldRunner{
	
	public static void main(String wind[]){

		WindShield w = new WindShield("Saint Gobain");
		w.getWindShieldDetails();

		WindShield w1 = new WindShield("AIS", "WS202");
		w1.getWindShieldDetails();

		WindShield w2 = new WindShield("AGC", "WS303", "Glass");
		w2.getWindShieldDetails();

		WindShield w3 = new WindShield("Saint Gobain", "WS101", "Glass", "Clear");
		w3.getWindShieldDetails();

		WindShield w4 = new WindShield("AIS", "WS202", "Glass", "Clear", "Medium");
		w4.getWindShieldDetails();

		WindShield w5 = new WindShield("AGC", "WS303", "Glass", "Tinted", "Large", "Front");
		w5.getWindShieldDetails();

		WindShield w6 = new WindShield("Saint Gobain", "WS101", "Glass", "Clear", "Large", "Front", "Car");
		w6.getWindShieldDetails();

		WindShield w7 = new WindShield("AIS", "WS202", "Glass", "Clear", "Medium", "Front", "Car", "6mm");
		w7.getWindShieldDetails();

		WindShield w8 = new WindShield("AGC", "WS303", "Glass", "Tinted", "Large", "Front", "SUV", "6mm", "Curved");
		w8.getWindShieldDetails();

		WindShield w9 = new WindShield("Saint Gobain", "WS101", "Glass", "Clear", "Large", "Front", "Car", "5mm", "Curved", 8000);
		w9.getWindShieldDetails();

		WindShield w10 = new WindShield("AIS", 9000);
		w10.getWindShieldDetails();

		WindShield w11 = new WindShield("AGC", "WS303", 12000);
		w11.getWindShieldDetails();

		WindShield w12 = new WindShield("Saint Gobain", "Car", "Front", 8000);
		w12.getWindShieldDetails();
	}
}