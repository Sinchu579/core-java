class InkPadRunner{

	public static void main(String ink[]){

		InkPad i = new InkPad("Blue Ink Pad", "Camlin", "Blue", "Medium", "Square", "Foam", "Stamp Pad", 1, "100g", 50);
		i.getInkPadDetails();

		InkPad i1 = new InkPad("Black Ink Pad", "Camlin", "Black", "Large", "Square", "Foam", "Stamp Pad", 1, "150g", 70);
		i1.getInkPadDetails();

		InkPad i2 = new InkPad("Red Ink Pad", "Classmate", "Red", "Small", "Round", "Foam", "Stamp Pad", 1, "80g", 40);
		i2.getInkPadDetails();

	}
}