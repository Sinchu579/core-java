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

	Tyre(String brand, String model, String size, String type, String material, String color, String vehicle, String width, String weight, double price){
		System.out.println("\nTyre constructor is invoked");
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
