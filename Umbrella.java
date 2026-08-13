class Umbrella{
	
	String brand;
	String color;
	String size;
	String material;
	String type;
	String handle;
	String design;
	String weight;
	String length;
	double price;

	Umbrella(String brand){
		System.out.println("\nUmbrella constructor 1 is invoked");
		this.brand = brand;
	}

	Umbrella(String brand, String color){
		System.out.println("\nUmbrella constructor 2 is invoked");
		this.brand = brand;
		this.color = color;
	}

	Umbrella(String brand, String color, String size){
		System.out.println("\nUmbrella constructor 3 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
	}

	Umbrella(String brand, String color, String size, String material){
		System.out.println("\nUmbrella constructor 4 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
	}

	Umbrella(String brand, String color, String size, String material, String type){
		System.out.println("\nUmbrella constructor 5 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
	}

	Umbrella(String brand, String color, String size, String material, String type, String handle){
		System.out.println("\nUmbrella constructor 6 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
		this.handle = handle;
	}

	Umbrella(String brand, String color, String size, String material, String type, String handle, String design){
		System.out.println("\nUmbrella constructor 7 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
		this.handle = handle;
		this.design = design;
	}

	Umbrella(String brand, String color, String size, String material, String type, String handle, String design, String weight){
		System.out.println("\nUmbrella constructor 8 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
		this.handle = handle;
		this.design = design;
		this.weight = weight;
	}

	Umbrella(String brand, String color, String size, String material, String type, String handle, String design, String weight, String length){
		System.out.println("\nUmbrella constructor 9 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
		this.handle = handle;
		this.design = design;
		this.weight = weight;
		this.length = length;
	}

	Umbrella(String brand, String color, String size, String material, String type, String handle, String design, String weight, String length, double price){
		System.out.println("\nUmbrella constructor 10 is invoked");
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.material = material;
		this.type = type;
		this.handle = handle;
		this.design = design;
		this.weight = weight;
		this.length = length;
		this.price = price;
	}

	Umbrella(String brand, double price){
		System.out.println("\nUmbrella constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	Umbrella(String brand, String color, double price){
		System.out.println("\nUmbrella constructor 12 is invoked");
		this.brand = brand;
		this.color = color;
		this.price = price;
	}

	Umbrella(String brand, String type, String design, double price){
		System.out.println("\nUmbrella constructor 13 is invoked");
		this.brand = brand;
		this.type = type;
		this.design = design;
		this.price = price;
	}

	public void getUmbrellaDetails(){
		System.out.println("umbrella details started");
		System.out.println("The brand is " + brand);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The material is " + material);
		System.out.println("The type is " + type);
		System.out.println("The handle is " + handle);
		System.out.println("The design is " + design);
		System.out.println("The weight is " + weight);
		System.out.println("The length is " + length);
		System.out.println("The price is " + price);
		System.out.println("umbrella details ended");
	}
}