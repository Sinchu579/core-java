class SoftDrinkRunner{

public static void main(String drinks[]){

	SoftDrink s = new SoftDrink("Coke", "Coca Cola", "Cola", "Black", "Medium", "Carbonated", "Bottle", "500ml", 40, "India");
	s.getSoftDrinkDetails();

	SoftDrink s1 = new SoftDrink("Sprite", "Coca Cola", "Lemon", "Clear", "Medium", "Carbonated", "Bottle", "500ml", 40, "India");
	s1.getSoftDrinkDetails();

	SoftDrink s2 = new SoftDrink("Pepsi", "PepsiCo", "Cola", "Black", "Large", "Carbonated", "Bottle", "750ml", 50, "India");
	s2.getSoftDrinkDetails();

}
}