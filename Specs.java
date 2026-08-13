class Specs{
	
	String brand;
	String color;
	String frame;
	String lens;
	String shape;
	String size;
	String model;
	String material;
	String type;
	double price;

	Specs(String brand){
		System.out.println("\nSpecs constructor 1 is invoked");
		this.brand = brand;
	}

	Specs(String brand, String color){
		System.out.println("\nSpecs constructor 2 is invoked");
		this.brand = brand;
		this.color = color;
	}

	Specs(String brand, String color, String frame){
		System.out.println("\nSpecs constructor 3 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
	}

	Specs(String brand, String color, String frame, String lens){
		System.out.println("\nSpecs constructor 4 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
	}

	Specs(String brand, String color, String frame, String lens, String shape){
		System.out.println("\nSpecs constructor 5 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
	}

	Specs(String brand, String color, String frame, String lens, String shape, String size){
		System.out.println("\nSpecs constructor 6 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
	}

	Specs(String brand, String color, String frame, String lens, String shape, String size, String model){
		System.out.println("\nSpecs constructor 7 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
		this.model = model;
	}

	Specs(String brand, String color, String frame, String lens, String shape, String size, String model, String material){
		System.out.println("\nSpecs constructor 8 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
		this.model = model;
		this.material = material;
	}

	Specs(String brand, String color, String frame, String lens, String shape, String size, String model, String material, String type){
		System.out.println("\nSpecs constructor 9 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
		this.model = model;
		this.material = material;
		this.type = type;
	}

	Specs(String brand, String color, String frame, String lens, String shape, String size, String model, String material, String type, double price){
		System.out.println("\nSpecs constructor 10 is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
		this.model = model;
		this.material = material;
		this.type = type;
		this.price = price;
	}

	Specs(String brand, double price){
		System.out.println("\nSpecs constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	Specs(String brand, String model, double price){
		System.out.println("\nSpecs constructor 12 is invoked");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	Specs(String brand, String lens, String type, double price){
		System.out.println("\nSpecs constructor 13 is invoked");
		this.brand = brand;
		this.lens = lens;
		this.type = type;
		this.price = price;
	}

	public void getSpecsDetails(){
		System.out.println("Specs details started");
		System.out.println("The brand is " + brand);
		System.out.println("The color is " + color);
		System.out.println("The frame is " + frame);
		System.out.println("The lens is " + lens);
		System.out.println("The shape is " + shape);
		System.out.println("The size is " + size);
		System.out.println("The model is " + model);
		System.out.println("The material is " + material);
		System.out.println("The type is " + type);
		System.out.println("The price is " + price);
		System.out.println("specs details ended");
	}
}