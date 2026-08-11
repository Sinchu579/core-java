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

	Xerox(String brand, String model, String color, String type, String speed, String size, String weight, int capacity, String technology, double price){
		System.out.println("\nXerox constructor is invoked");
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