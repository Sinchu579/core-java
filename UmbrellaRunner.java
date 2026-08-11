class UmbrellaRunner{

	public static void main(String rain[]){

		Umbrella u = new Umbrella("Puma", "Black", "Large", "Nylon", "Rain", "Plastic", "Plain", "500g", "80cm", 1000);
		u.getUmbrellaDetails();

		Umbrella u1 = new Umbrella("Wildcraft", "Blue", "Medium", "Polyester", "Rain", "Rubber", "Printed", "400g", "75cm", 800);
		u1.getUmbrellaDetails();

		Umbrella u2 = new Umbrella("Skybags", "Red", "Large", "Nylon", "Rain", "Plastic", "Printed", "600g", "85cm", 1200);
		u2.getUmbrellaDetails();

	}
}