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

	Boomer(String name, String color, String material, String shape, String brand, String size, String type, String design, String weight, double price){
		System.out.println("\nBoomer constructor is invoked");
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