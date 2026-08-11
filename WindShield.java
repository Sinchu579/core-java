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

	WindShield(String brand, String model, String material, String color, String size, String type, String vehicle, String thickness, String shape, double price){
		System.out.println("\nWindShield constructor is invoked");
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
