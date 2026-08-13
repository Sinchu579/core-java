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

	ThinkPad(String brand){
		System.out.println("\nThinkPad constructor 1 is invoked");
		this.brand = brand;
	}

	ThinkPad(String brand, String model){
		System.out.println("\nThinkPad constructor 2 is invoked");
		this.brand = brand;
		this.model = model;
	}

	ThinkPad(String brand, String model, String processor){
		System.out.println("\nThinkPad constructor 3 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
	}

	ThinkPad(String brand, String model, String processor, String ram){
		System.out.println("\nThinkPad constructor 4 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage){
		System.out.println("\nThinkPad constructor 5 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color){
		System.out.println("\nThinkPad constructor 6 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
		this.color = color;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color, String display){
		System.out.println("\nThinkPad constructor 7 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
		this.color = color;
		this.display = display;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color, String display, String operatingSystem){
		System.out.println("\nThinkPad constructor 8 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
		this.color = color;
		this.display = display;
		this.operatingSystem = operatingSystem;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color, String display, String operatingSystem, String weight){
		System.out.println("\nThinkPad constructor 9 is invoked");
		this.brand = brand;
		this.model = model;
		this.processor = processor;
		this.ram = ram;
		this.storage = storage;
		this.color = color;
		this.display = display;
		this.operatingSystem = operatingSystem;
		this.weight = weight;
	}

	ThinkPad(String brand, String model, String processor, String ram, String storage, String color, String display, String operatingSystem, String weight, double price){
		System.out.println("\nThinkPad constructor 10 is invoked");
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

	ThinkPad(String brand, double price){
		System.out.println("\nThinkPad constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	ThinkPad(String brand, String model, double price){
		System.out.println("\nThinkPad constructor 12 is invoked");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	ThinkPad(String brand, String processor, String ram, double price){
		System.out.println("\nThinkPad constructor 13 is invoked");
		this.brand = brand;
		this.processor = processor;
		this.ram = ram;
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