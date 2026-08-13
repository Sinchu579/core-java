class UmbrellaRunner{
	
	public static void main(String rain[]){

		Umbrella u = new Umbrella("Puma");
		u.getUmbrellaDetails();

		Umbrella u1 = new Umbrella("Wildcraft", "Blue");
		u1.getUmbrellaDetails();

		Umbrella u2 = new Umbrella("Skybags", "Red", "Large");
		u2.getUmbrellaDetails();

		Umbrella u3 = new Umbrella("Puma", "Black", "Large", "Nylon");
		u3.getUmbrellaDetails();

		Umbrella u4 = new Umbrella("Wildcraft", "Blue", "Medium", "Polyester", "Rain");
		u4.getUmbrellaDetails();

		Umbrella u5 = new Umbrella("Skybags", "Red", "Large", "Nylon", "Rain", "Plastic");
		u5.getUmbrellaDetails();

		Umbrella u6 = new Umbrella("Puma", "Black", "Large", "Nylon", "Rain", "Plastic", "Plain");
		u6.getUmbrellaDetails();

		Umbrella u7 = new Umbrella("Wildcraft", "Blue", "Medium", "Polyester", "Rain", "Rubber", "Printed", "400g");
		u7.getUmbrellaDetails();

		Umbrella u8 = new Umbrella("Skybags", "Red", "Large", "Nylon", "Rain", "Plastic", "Printed", "600g", "85cm");
		u8.getUmbrellaDetails();

		Umbrella u9 = new Umbrella("Puma", "Black", "Large", "Nylon", "Rain", "Plastic", "Plain", "500g", "80cm", 1000);
		u9.getUmbrellaDetails();

		Umbrella u10 = new Umbrella("Wildcraft", 800);
		u10.getUmbrellaDetails();

		Umbrella u11 = new Umbrella("Skybags", "Red", 1200);
		u11.getUmbrellaDetails();

		Umbrella u12 = new Umbrella("Puma", "Rain", "Plain", 1000);
		u12.getUmbrellaDetails();
	}
}