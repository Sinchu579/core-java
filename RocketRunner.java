class RocketRunner{

	public static void main(String roc[]){

		Rocket r = new Rocket("PSLV", "India", "Space", "White", "Metal", "Large", "PSLV-C1", "Liquid", "20000kg", "Active");
		r.getRocketDetails();

		Rocket r1 = new Rocket("Falcon", "USA", "Space", "White", "Metal", "Large", "F9", "Liquid", "500000kg", "Active");
		r1.getRocketDetails();

		Rocket r2 = new Rocket("Ariane", "France", "Space", "White", "Metal", "Large", "A5", "Liquid", "750000kg", "Active");
		r2.getRocketDetails();

	}
}