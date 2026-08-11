class Specs{

	String brand;
	String color;
	String frame;
	String lens;
	String shape;
	String size;
	String model;
	String material;
	String type;
	double price;

	Specs(String brand, String color, String frame, String lens, String shape, String size, String model, String material, String type, double price){
		System.out.println("\nSpecs constructor is invoked");
		this.brand = brand;
		this.color = color;
		this.frame = frame;
		this.lens = lens;
		this.shape = shape;
		this.size = size;
		this.model = model;
		this.material = material;
		this.type = type;
		this.price = price;
	}

	public void getSpecsDetails(){
		System.out.println("Specs details started");
		System.out.println("The brand is " + brand);
		System.out.println("The color is " + color);
		System.out.println("The frame is " + frame);
		System.out.println("The lens is " + lens);
		System.out.println("The shape is " + shape);
		System.out.println("The size is " + size);
		System.out.println("The model is " + model);
		System.out.println("The material is " + material);
		System.out.println("The type is " + type);
		System.out.println("The price is " + price);
		System.out.println("specs details ended");
	}

}