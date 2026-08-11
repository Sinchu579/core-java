class TyreRunner{

	public static void main(String tyre[]){

		Tyre t = new Tyre("MRF", "ZVTV", "15 inch", "Tubeless", "Rubber", "Black", "Car", "195mm", "8kg", 5000);
		t.getTyreDetails();

		Tyre t1 = new Tyre("CEAT", "Milaze", "16 inch", "Tubeless", "Rubber", "Black", "Car", "205mm", "9kg", 5500);
		t1.getTyreDetails();

		Tyre t2 = new Tyre("Apollo", "Amazer", "14 inch", "Tubeless", "Rubber", "Black", "Car", "185mm", "7kg", 4500);
		t2.getTyreDetails();

	}
}