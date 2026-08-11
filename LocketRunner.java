class LocketRunner{

    public static void main(String[] locket) {
		Locket l1 = new Locket("Heart Locket", "Gold", "Golden", "Heart", "Tanishq", "Small", "Simple", 5000, "10g", "Pendant");
		l1.getLocketDetails();
       
        Locket l2 = new Locket("Round Locket", "Silver", "Silver", "Round", "Malabar", "Medium", "Classic", 3000,  "15g", "Pendant");
		l1.getLocketDetails();
		
        Locket l3 = new Locket("Star Locket", "Gold", "Golden", "Star", "Kalyan", "Small", "Modern", 4500, "8g", "Pendant");
		l3.getLocketDetails();
    }
}