class CarrierService{
	
	public static void pickUpPackage(){
		System.out.println("pickUpPackage started");
		HubRouter.sortToZipCode();
		System.out.println("pickUpPackage started");
	}
}