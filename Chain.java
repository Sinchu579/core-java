class Chain{
	
	String name;
	String material;
	String color;
	String length;
	String design;
	String brand;
	String type;
	String size;
	String weight;
	double price;

	Chain(String name){
		System.out.println("\nChain constructor 1 is invoked");
		this.name = name;
	}

	Chain(String name, String material){
		System.out.println("\nChain constructor 2 is invoked");
		this.name = name;
		this.material = material;
	}

	Chain(String name, String material, String color){
		System.out.println("\nChain constructor 3 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
	}

	Chain(String name, String material, String color, String length){
		System.out.println("\nChain constructor 4 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
	}

	Chain(String name, String material, String color, String length, String design){
		System.out.println("\nChain constructor 5 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
	}

	Chain(String name, String material, String color, String length, String design, String brand){
		System.out.println("\nChain constructor 6 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
		this.brand = brand;
	}

	Chain(String name, String material, String color, String length, String design, String brand, String type){
		System.out.println("\nChain constructor 7 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
		this.brand = brand;
		this.type = type;
	}

	Chain(String name, String material, String color, String length, String design, String brand, String type, String size){
		System.out.println("\nChain constructor 8 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
		this.brand = brand;
		this.type = type;
		this.size = size;
	}

	Chain(String name, String material, String color, String length, String design, String brand, String type, String size, String weight){
		System.out.println("\nChain constructor 9 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
		this.brand = brand;
		this.type = type;
		this.size = size;
		this.weight = weight;
	}

	Chain(String name, String material, String color, String length, String design, String brand, String type, String size, String weight, double price){
		System.out.println("\nChain constructor 10 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.length = length;
		this.design = design;
		this.brand = brand;
		this.type = type;
		this.size = size;
		this.weight = weight;
		this.price = price;
	}

	Chain(String name, double price){
		System.out.println("\nChain constructor 11 is invoked");
		this.name = name;
		this.price = price;
	}

	Chain(String name, String brand, double price){
		System.out.println("\nChain constructor 12 is invoked");
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	Chain(String name, String material, String color, double price){
		System.out.println("\nChain constructor 13 is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.price = price;
	}

	public void getChainDetails(){
		System.out.println("chain details started");
		System.out.println("The name is " + name);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The length is " + length);
		System.out.println("The design is " + design);
		System.out.println("The brand is " + brand);
		System.out.println("The type is " + type);
		System.out.println("The size is " + size);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("chain details ended");
	}
}