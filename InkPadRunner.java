class InkPadRunner{
	
	public static void main(String ink[]){

		InkPad i = new InkPad("Blue Ink Pad", 80);
		i.getInkPadDetails();

		InkPad i1 = new InkPad("Black Ink Pad", "Camlin");
		i1.getInkPadDetails();

		InkPad i2 = new InkPad("Red Ink Pad", "Classmate", "Red");
		i2.getInkPadDetails();

		InkPad i3 = new InkPad("Green Ink Pad", "Camlin", "Green", "Medium");
		i3.getInkPadDetails();

		InkPad i4 = new InkPad("Blue Ink Pad", "Camlin", "Blue", "Medium", "Square");
		i4.getInkPadDetails();

		InkPad i5 = new InkPad("Black Ink Pad", "Camlin", "Black", "Large", "Square", "Foam");
		i5.getInkPadDetails();

		InkPad i6 = new InkPad("Red Ink Pad", "Classmate", "Red", "Small", "Round", "Foam", "Stamp Pad");
		i6.getInkPadDetails();

		InkPad i7 = new InkPad("Blue Ink Pad", "Camlin", "Blue", "Medium", "Square", "Foam", "Stamp Pad", 1);
		i7.getInkPadDetails();

		InkPad i8 = new InkPad("Black Ink Pad", "Camlin", "Black", "Large", "Square", "Foam", "Stamp Pad", 1, "150g");
		i8.getInkPadDetails();

		InkPad i9 = new InkPad("Blue Ink Pad", "Camlin", "Blue", "Medium", "Square", "Foam", "Stamp Pad", 1, "100g", 50);
		i9.getInkPadDetails();

		InkPad i10 = new InkPad("Red Ink Pad", 1);
		i10.getInkPadDetails();

		InkPad i11 = new InkPad("Black Ink Pad", "Camlin", 70);
		i11.getInkPadDetails();

		InkPad i12 = new InkPad("Blue Ink Pad", "Blue", 1, 50);
		i12.getInkPadDetails();
	}
}