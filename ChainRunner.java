class ChainRunner{
	
	public static void main(String chain[]){

		Chain c = new Chain("Gold Chain");
		c.getChainDetails();

		Chain c1 = new Chain("Silver Chain", "Silver");
		c1.getChainDetails();

		Chain c2 = new Chain("Black Chain", "Steel", "Black");
		c2.getChainDetails();

		Chain c3 = new Chain("Diamond Chain", "Gold", "Golden", "20 inch");
		c3.getChainDetails();

		Chain c4 = new Chain("Pearl Chain", "Silver", "Silver", "22 inch", "Classic");
		c4.getChainDetails();

		Chain c5 = new Chain("Gold Chain", "Gold", "Golden", "20 inch", "Simple", "Tanishq");
		c5.getChainDetails();

		Chain c6 = new Chain("Silver Chain", "Silver", "Silver", "22 inch", "Classic", "Malabar", "Neck Chain");
		c6.getChainDetails();

		Chain c7 = new Chain("Black Chain", "Steel", "Black", "18 inch", "Modern", "Fossil", "Neck Chain", "Small");
		c7.getChainDetails();

		Chain c8 = new Chain("Gold Chain", "Gold", "Golden", "20 inch", "Simple", "Tanishq", "Neck Chain", "Medium", "20g");
		c8.getChainDetails();

		Chain c9 = new Chain("Silver Chain", "Silver", "Silver", "22 inch", "Classic", "Malabar", "Neck Chain", "Large", "25g", 3000);
		c9.getChainDetails();

		Chain c10 = new Chain("Black Chain", 2500);
		c10.getChainDetails();

		Chain c11 = new Chain("Gold Chain", "Tanishq", 60000);
		c11.getChainDetails();

		Chain c12 = new Chain("Silver Chain", "Silver", "Silver", 3000);
		c12.getChainDetails();
	}
}