class ThinkPadRunner{
	
	public static void main(String pad[]){

		ThinkPad t = new ThinkPad("Lenovo");
		t.getThinkPadDetails();

		ThinkPad t1 = new ThinkPad("Lenovo", "E14");
		t1.getThinkPadDetails();

		ThinkPad t2 = new ThinkPad("Lenovo", "E15", "i7");
		t2.getThinkPadDetails();

		ThinkPad t3 = new ThinkPad("Lenovo", "E14", "i5", "8GB");
		t3.getThinkPadDetails();

		ThinkPad t4 = new ThinkPad("Lenovo", "E15", "i7", "16GB", "1TB");
		t4.getThinkPadDetails();

		ThinkPad t5 = new ThinkPad("Lenovo", "T14", "i5", "16GB", "512GB", "Black");
		t5.getThinkPadDetails();

		ThinkPad t6 = new ThinkPad("Lenovo", "E14", "i5", "8GB", "512GB", "Black", "14 inch");
		t6.getThinkPadDetails();

		ThinkPad t7 = new ThinkPad("Lenovo", "E15", "i7", "16GB", "1TB", "Black", "15 inch", "Windows");
		t7.getThinkPadDetails();

		ThinkPad t8 = new ThinkPad("Lenovo", "T14", "i5", "16GB", "512GB", "Black", "14 inch", "Windows", "1.5kg");
		t8.getThinkPadDetails();

		ThinkPad t9 = new ThinkPad("Lenovo", "E14", "i5", "8GB", "512GB", "Black", "14 inch", "Windows", "1.6kg", 60000);
		t9.getThinkPadDetails();

		ThinkPad t10 = new ThinkPad("Lenovo", 80000);
		t10.getThinkPadDetails();

		ThinkPad t11 = new ThinkPad("Lenovo", "T14", 75000);
		t11.getThinkPadDetails();

		ThinkPad t12 = new ThinkPad("Lenovo", "i5", "16GB", 75000);
		t12.getThinkPadDetails();
	}
}