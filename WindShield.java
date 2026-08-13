class WindShield{
	
	String brand;
	String model;
	String material;
	String color;
	String size;
	String type;
	String vehicle;
	String thickness;
	String shape;
	double price;

	WindShield(String brand){
		System.out.println("\nWindShield constructor 1 is invoked");
		this.brand = brand;
	}

	WindShield(String brand, String model){
		System.out.println("\nWindShield constructor 2 is invoked");
		this.brand = brand;
		this.model = model;
	}

	WindShield(String brand, String model, String material){
		System.out.println("\nWindShield constructor 3 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
	}

	WindShield(String brand, String model, String material, String color){
		System.out.println("\nWindShield constructor 4 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
	}

	WindShield(String brand, String model, String material, String color, String size){
		System.out.println("\nWindShield constructor 5 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
	}

	WindShield(String brand, String model, String material, String color, String size, String type){
		System.out.println("\nWindShield constructor 6 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
		this.type = type;
	}

	WindShield(String brand, String model, String material, String color, String size, String type, String vehicle){
		System.out.println("\nWindShield constructor 7 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
		this.type = type;
		this.vehicle = vehicle;
	}

	WindShield(String brand, String model, String material, String color, String size, String type, String vehicle, String thickness){
		System.out.println("\nWindShield constructor 8 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
		this.type = type;
		this.vehicle = vehicle;
		this.thickness = thickness;
	}

	WindShield(String brand, String model, String material, String color, String size, String type, String vehicle, String thickness, String shape){
		System.out.println("\nWindShield constructor 9 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
		this.type = type;
		this.vehicle = vehicle;
		this.thickness = thickness;
		this.shape = shape;
	}

	WindShield(String brand, String model, String material, String color, String size, String type, String vehicle, String thickness, String shape, double price){
		System.out.println("\nWindShield constructor 10 is invoked");
		this.brand = brand;
		this.model = model;
		this.material = material;
		this.color = color;
		this.size = size;
		this.type = type;
		this.vehicle = vehicle;
		this.thickness = thickness;
		this.shape = shape;
		this.price = price;
	}

	WindShield(String brand, double price){
		System.out.println("\nWindShield constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	WindShield(String brand, String model, double price){
		System.out.println("\nWindShield constructor 12 is invoked");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	WindShield(String brand, String vehicle, String type, double price){
		System.out.println("\nWindShield constructor 13 is invoked");
		this.brand = brand;
		this.vehicle = vehicle;
		this.type = type;
		this.price = price;
	}

	public void getWindShieldDetails(){
		System.out.println("windShield details started");
		System.out.println("The brand is " + brand);
		System.out.println("The model is " + model);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The type is " + type);
		System.out.println("The vehicle is " + vehicle);
		System.out.println("The thickness is " + thickness);
		System.out.println("The shape is " + shape);
		System.out.println("The price is " + price);
		System.out.println("windShield details ended");
	}
}