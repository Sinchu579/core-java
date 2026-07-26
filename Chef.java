class Chef{
	
	public static void prepareOrder(){
		System.out.println("order preparing started");
		
		Ingredient.checkStock();
		
		System.out.println("order preparing ended");
	}
}