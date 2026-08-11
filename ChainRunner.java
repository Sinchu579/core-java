class ChainRunner{

	public static void main(String chain[]){

		Chain c = new Chain("Gold Chain", "Gold", "Golden", "20 inch", "Simple", "Tanishq", "Neck Chain", "Medium", "20g", 60000);
		c.getChainDetails();

		Chain c1 = new Chain("Silver Chain", "Silver", "Silver", "22 inch", "Classic", "Malabar", "Neck Chain", "Large", "25g", 3000);
		c1.getChainDetails();

		Chain c2 = new Chain("Black Chain", "Steel", "Black", "18 inch", "Modern", "Fossil", "Neck Chain", "Small", "15g", 2500);
		c2.getChainDetails();

	}
}