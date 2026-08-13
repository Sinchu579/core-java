class Boomer{
	
	String name;
	String color;
	String material;
	String shape;
	String brand;
	String size;
	String type;
	String design;
	String weight;
	double price;

	Boomer(String name){
		System.out.println("\nBoomer constructor 1 is invoked");
		this.name = name;
	}

	Boomer(String name, String color){
		System.out.println("\nBoomer constructor 2 is invoked");
		this.name = name;
		this.color = color;
	}

	Boomer(String name, String color, String material){
		System.out.println("\nBoomer constructor 3 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
	}

	Boomer(String name, String color, String material, String shape){
		System.out.println("\nBoomer constructor 4 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
	}

	Boomer(String name, String color, String material, String shape, String brand){
		System.out.println("\nBoomer constructor 5 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
	}

	Boomer(String name, String color, String material, String shape, String brand, String size){
		System.out.println("\nBoomer constructor 6 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
		this.size = size;
	}

	Boomer(String name, String color, String material, String shape, String brand, String size, String type){
		System.out.println("\nBoomer constructor 7 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
		this.size = size;
		this.type = type;
	}

	Boomer(String name, String color, String material, String shape, String brand, String size, String type, String design){
		System.out.println("\nBoomer constructor 8 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
		this.size = size;
		this.type = type;
		this.design = design;
	}

	Boomer(String name, String color, String material, String shape, String brand, String size, String type, String design, String weight){
		System.out.println("\nBoomer constructor 9 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
		this.size = size;
		this.type = type;
		this.design = design;
		this.weight = weight;
	}

	Boomer(String name, String color, String material, String shape, String brand, String size, String type, String design, String weight, double price){
		System.out.println("\nBoomer constructor 10 is invoked");
		this.name = name;
		this.color = color;
		this.material = material;
		this.shape = shape;
		this.brand = brand;
		this.size = size;
		this.type = type;
		this.design = design;
		this.weight = weight;
		this.price = price;
	}

	Boomer(String name, double price){
		System.out.println("\nBoomer constructor 11 is invoked");
		this.name = name;
		this.price = price;
	}

	Boomer(String name, String brand, double price){
		System.out.println("\nBoomer constructor 12 is invoked");
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	Boomer(String name, String color, String brand, double price){
		System.out.println("\nBoomer constructor 13 is invoked");
		this.name = name;
		this.color = color;
		this.brand = brand;
		this.price = price;
	}

	public void getBoomerDetails(){
		System.out.println("boomer details started");
		System.out.println("The name is " + name);
		System.out.println("The color is " + color);
		System.out.println("The material is " + material);
		System.out.println("The shape is " + shape);
		System.out.println("The brand is " + brand);
		System.out.println("The size is " + size);
		System.out.println("The type is " + type);
		System.out.println("The design is " + design);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("boomer details ended");
	}
}