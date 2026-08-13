class Xerox{
	
	String brand;
	String model;
	String color;
	String type;
	String speed;
	String size;
	String weight;
	int capacity;
	String technology;
	double price;

	Xerox(String brand){
		System.out.println("\nXerox constructor 1 is invoked");
		this.brand = brand;
	}

	Xerox(String brand, String model){
		System.out.println("\nXerox constructor 2 is invoked");
		this.brand = brand;
		this.model = model;
	}

	Xerox(String brand, String model, String color){
		System.out.println("\nXerox constructor 3 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
	}

	Xerox(String brand, String model, String color, String type){
		System.out.println("\nXerox constructor 4 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
	}

	Xerox(String brand, String model, String color, String type, String speed){
		System.out.println("\nXerox constructor 5 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
	}

	Xerox(String brand, String model, String color, String type, String speed, String size){
		System.out.println("\nXerox constructor 6 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
		this.size = size;
	}

	Xerox(String brand, String model, String color, String type, String speed, String size, String weight){
		System.out.println("\nXerox constructor 7 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
		this.size = size;
		this.weight = weight;
	}

	Xerox(String brand, String model, String color, String type, String speed, String size, String weight, int capacity){
		System.out.println("\nXerox constructor 8 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
		this.size = size;
		this.weight = weight;
		this.capacity = capacity;
	}

	Xerox(String brand, String model, String color, String type, String speed, String size, String weight, int capacity, String technology){
		System.out.println("\nXerox constructor 9 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
		this.size = size;
		this.weight = weight;
		this.capacity = capacity;
		this.technology = technology;
	}

	Xerox(String brand, String model, String color, String type, String speed, String size, String weight, int capacity, String technology, double price){
		System.out.println("\nXerox constructor 10 is invoked");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.type = type;
		this.speed = speed;
		this.size = size;
		this.weight = weight;
		this.capacity = capacity;
		this.technology = technology;
		this.price = price;
	}

	Xerox(String brand, double price){
		System.out.println("\nXerox constructor 11 is invoked");
		this.brand = brand;
		this.price = price;
	}

	Xerox(String brand, String model, double price){
		System.out.println("\nXerox constructor 12 is invoked");
		this.brand = brand;
		this.model = model;
		this.price = price;
	}

	Xerox(String brand, int capacity, String technology, double price){
		System.out.println("\nXerox constructor 13 is invoked");
		this.brand = brand;
		this.capacity = capacity;
		this.technology = technology;
		this.price = price;
	}

	public void getXeroxDetails(){
		System.out.println("xerox details started");
		System.out.println("The brand is " + brand);
		System.out.println("The model is " + model);
		System.out.println("The color is " + color);
		System.out.println("The type is " + type);
		System.out.println("The speed is " + speed);
		System.out.println("The size is " + size);
		System.out.println("The weight is " + weight);
		System.out.println("The capacity is " + capacity);
		System.out.println("The technology is " + technology);
		System.out.println("The price is " + price);
		System.out.println("xerox details ended");
	}
}