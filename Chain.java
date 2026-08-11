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

	Chain(String name, String material, String color, String length, String design, String brand, String type, String size, String weight, double price){
		System.out.println("\nChain constructor is invoked");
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