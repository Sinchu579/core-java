class SoftDrinkRunner{
	
	public static void main(String drinks[]){

		SoftDrink s = new SoftDrink("Coke");
		s.getSoftDrinkDetails();

		SoftDrink s1 = new SoftDrink("Sprite", "Coca Cola");
		s1.getSoftDrinkDetails();

		SoftDrink s2 = new SoftDrink("Pepsi", "PepsiCo", "Cola");
		s2.getSoftDrinkDetails();

		SoftDrink s3 = new SoftDrink("Coke", "Coca Cola", "Cola", "Black");
		s3.getSoftDrinkDetails();

		SoftDrink s4 = new SoftDrink("Sprite", "Coca Cola", "Lemon", "Clear", "Medium");
		s4.getSoftDrinkDetails();

		SoftDrink s5 = new SoftDrink("Pepsi", "PepsiCo", "Cola", "Black", "Large", "Carbonated");
		s5.getSoftDrinkDetails();

		SoftDrink s6 = new SoftDrink("Coke", "Coca Cola", "Cola", "Black", "Medium", "Carbonated", "Bottle");
		s6.getSoftDrinkDetails();

		SoftDrink s7 = new SoftDrink("Sprite", "Coca Cola", "Lemon", "Clear", "Medium", "Carbonated", "Bottle", "500ml");
		s7.getSoftDrinkDetails();

		SoftDrink s8 = new SoftDrink("Pepsi", "PepsiCo", "Cola", "Black", "Large", "Carbonated", "Bottle", "750ml", 50);
		s8.getSoftDrinkDetails();

		SoftDrink s9 = new SoftDrink("Coke", "Coca Cola", "Cola", "Black", "Medium", "Carbonated", "Bottle", "500ml", 40, "India");
		s9.getSoftDrinkDetails();

		SoftDrink s10 = new SoftDrink("Sprite", 40);
		s10.getSoftDrinkDetails();

		SoftDrink s11 = new SoftDrink("Pepsi", "PepsiCo", 50);
		s11.getSoftDrinkDetails();

		SoftDrink s12 = new SoftDrink("Coke", "Cola", "500ml", 40);
		s12.getSoftDrinkDetails();
	}
}