class Waiter{
	
	public static void takeOrder(){
		System.out.println("taking order started");
		
		OrderSystem.sendOrderToKitchen();
		
		System.out.println("taking order ended");
	}
}