class ThinkPad{

	String brand;
	String model;
	String processor;
	String ram;
	String storage;
	String color;
	String display;
	String operatingSystem;
	String weight;
	double price;

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color, String display, String operatingSystem, String weight, double price){
		System.out.println("\nThinkPad constructor is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
		this.color = color;
		this.display = display;
		this.operatingSystem = operatingSystem;
		this.weight = weight;
		this.price = price;
	}

	public void getThinkPadDetails(){
		System.out.println("thinkPad details started");
		System.out.println("The brand is " + brand);
		System.out.println("The model is " + model);
		System.out.println("The processor is " + processor);
		System.out.println("The ram is " + ram);
		System.out.println("The storage is " + storage);
		System.out.println("The color is " + color);
		System.out.println("The display is " + display);
		System.out.println("The operatingSystem is " + operatingSystem);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("thinkPad details ended");
	}

}
