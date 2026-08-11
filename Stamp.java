class Stamp{

	String name;
	String brand;
	String shape;
	String size;
	String material;
	String color;
	String design;
	String type;
	String handle;
	double price;

	Stamp(String name, String brand, String shape, String size, String material, String color, String design, String type, String handle, double price){
		System.out.println("\nStamp constructor is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
		this.color = color;
		this.design = design;
		this.type = type;
		this.handle = handle;
		this.price = price;
	}

	public void getStampDetails(){
		System.out.println("stamp details started");
		System.out.println("The name is " + name);
		System.out.println("The brand is " + brand);
		System.out.println("The shape is " + shape);
		System.out.println("The size is " + size);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The design is " + design);
		System.out.println("The type is " + type);
		System.out.println("The handle is " + handle);
		System.out.println("The price is " + price);
		System.out.println("stamp details ended");
	}

}