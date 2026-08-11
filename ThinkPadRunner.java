class ThinkPadRunner{

	public static void main(String pad[]){

		ThinkPad t = new ThinkPad("Lenovo", "E14", "i5", "8GB", "512GB", "Black", "14 inch", "Windows", "1.6kg", 60000);
		t.getThinkPadDetails();

		ThinkPad t1 = new ThinkPad("Lenovo", "E15", "i7", "16GB", "1TB", "Black", "15 inch", "Windows", "1.8kg", 80000);
		t1.getThinkPadDetails();

		ThinkPad t2 = new ThinkPad("Lenovo", "T14", "i5", "16GB", "512GB", "Black", "14 inch", "Windows", "1.5kg", 75000);
		t2.getThinkPadDetails();

	}
}