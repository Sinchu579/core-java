class Tyre{
	
	String brand;
	String model;
	String size;
	String type;
	String material;
	String color;
	String vehicle;
	String width;
	String weight;
	double price;

	Tyre(String brand){
		System.out.println("\nTyre constructor 1 is invoked");
		this.brand = brand;
	}

	Tyre(String brand, String model){
		System.out.println("\nTyre constructor 2 is invoked");
		this.brand = brand;
		this.model = model;
	}

	Tyre(String brand, String model, String size){
		System.out.println("\nTyre constructor 3 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
	}

	Tyre(String brand, String model, String size, String type){
		System.out.println("\nTyre constructor 4 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
	}

	Tyre(String brand, String model, String size, String type, String material){
		System.out.println("\nTyre constructor 5 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
	}

	Tyre(String brand, String model, String size, String type, String material, String color){
		System.out.println("\nTyre constructor 6 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
		this.color = color;
	}

	Tyre(String brand, String model, String size, String type, String material, String color, String vehicle){
		System.out.println("\nTyre constructor 7 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
		this.color = color;
		this.vehicle = vehicle;
	}

	Tyre(String brand, String model, String size, String type, String material, String color, String vehicle, String width){
		System.out.println("\nTyre constructor 8 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
		this.color = color;
		this.vehicle = vehicle;
		this.width = width;
	}

	Tyre(String brand, String model, String size, String type, String material, String color, String vehicle, String width, String weight){
		System.out.println("\nTyre constructor 9 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
		this.color = color;
		this.vehicle = vehicle;
		this.width = width;
		this.weight = weight;
	}

	Tyre(String brand, String model, String size, String type, String material, String color, String vehicle, String width, String weight, double price){
		System.out.println("\nTyre constructor 10 is invoked");
		this.brand = brand;
		this.model = model;
		this.size = size;
		this.type = type;
		this.material = material;
		this.color = color;
		this.vehicle = vehicle;
		this.width = width;
		this.weight = weight;
		this.price = price;
	}

	Tyre(String brand, double price){
		System.out.println("\nTyre constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	Tyre(String brand, String model, double price){
		System.out.println("\nTyre constructor 12 is invoked");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	Tyre(String brand, String vehicle, String type, double price){
		System.out.println("\nTyre constructor 13 is invoked");
		this.brand = brand;
		this.vehicle = vehicle;
		this.type = type;
		this.price = price;
	}

	public void getTyreDetails(){
		System.out.println("tyre details started");
		System.out.println("The brand is " + brand);
		System.out.println("The model is " + model);
		System.out.println("The size is " + size);
		System.out.println("The type is " + type);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The vehicle is " + vehicle);
		System.out.println("The width is " + width);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("tyre details ended");
	}
}