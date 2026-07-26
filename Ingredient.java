class Ingredient{
	
	public static void checkStock(){
		System.out.println("checking ingredients started");
		
		Market.buyIngredient();
		
		System.out.println("checking ingredients ended");
	}
}