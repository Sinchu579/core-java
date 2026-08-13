class TyreRunner{
	
	public static void main(String tyre[]){

		Tyre t = new Tyre("MRF");
		t.getTyreDetails();

		Tyre t1 = new Tyre("CEAT", "Milaze");
		t1.getTyreDetails();

		Tyre t2 = new Tyre("Apollo", "Amazer", "14 inch");
		t2.getTyreDetails();

		Tyre t3 = new Tyre("MRF", "ZVTV", "15 inch", "Tubeless");
		t3.getTyreDetails();

		Tyre t4 = new Tyre("CEAT", "Milaze", "16 inch", "Tubeless", "Rubber");
		t4.getTyreDetails();

		Tyre t5 = new Tyre("Apollo", "Amazer", "14 inch", "Tubeless", "Rubber", "Black");
		t5.getTyreDetails();

		Tyre t6 = new Tyre("MRF", "ZVTV", "15 inch", "Tubeless", "Rubber", "Black", "Car");
		t6.getTyreDetails();

		Tyre t7 = new Tyre("CEAT", "Milaze", "16 inch", "Tubeless", "Rubber", "Black", "Car", "205mm");
		t7.getTyreDetails();

		Tyre t8 = new Tyre("Apollo", "Amazer", "14 inch", "Tubeless", "Rubber", "Black", "Car", "185mm", "7kg");
		t8.getTyreDetails();

		Tyre t9 = new Tyre("MRF", "ZVTV", "15 inch", "Tubeless", "Rubber", "Black", "Car", "195mm", "8kg", 5000);
		t9.getTyreDetails();

		Tyre t10 = new Tyre("CEAT", 5500);
		t10.getTyreDetails();

		Tyre t11 = new Tyre("Apollo", "Amazer", 4500);
		t11.getTyreDetails();

		Tyre t12 = new Tyre("MRF", "Car", "Tubeless", 5000);
		t12.getTyreDetails();
	}
}