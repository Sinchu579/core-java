class InkPad{

	String name;
	String brand;
	String color;
	String size;
	String shape;
	String material;
	String type;
	int quantity;
	String weight;
	double price;

	InkPad(String name, String brand, String color, String size, String shape, String material, String type, int quantity, String weight, double price){
		System.out.println("\nInkPad constructor is invoked");
		this.name = name;
		this.brand = brand;
		this.color = color;
		this.size = size;
		this.shape = shape;
		this.material = material;
		this.type = type;
		this.quantity = quantity;
		this.weight = weight;
		this.price = price;
	}

	public void getInkPadDetails(){
		System.out.println("inkPad details started");
		System.out.println("The name is " + name);
		System.out.println("The brand is " + brand);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The shape is " + shape);
		System.out.println("The material is " + material);
		System.out.println("The type is " + type);
		System.out.println("The quantity is " + quantity);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("inkPad details ended");
	}

}