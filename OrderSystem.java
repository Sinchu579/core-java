class OrderSystem{
	
	public static void sendOrderToKitchen(){
		System.out.println("order sending to kitchen started");
		
		Kitchen.cook();
		
		System.out.println("order sending to kitchen ended");
	}
}
