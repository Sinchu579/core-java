class Kitchen{
	
	public static void cook(){
		System.out.println("cook method started");
		
		Chef.prepareOrder();
		
		System.out.println("cook method ended");
	}
}