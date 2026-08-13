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

	Stamp(String name){
		System.out.println("\nStamp constructor 1 is invoked");
		this.name = name;
	}

	Stamp(String name, String brand){
		System.out.println("\nStamp constructor 2 is invoked");
		this.name = name;
		this.brand = brand;
	}

	Stamp(String name, String brand, String shape){
		System.out.println("\nStamp constructor 3 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
	}

	Stamp(String name, String brand, String shape, String size){
		System.out.println("\nStamp constructor 4 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
	}

	Stamp(String name, String brand, String shape, String size, String material){
		System.out.println("\nStamp constructor 5 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
	}

	Stamp(String name, String brand, String shape, String size, String material, String color){
		System.out.println("\nStamp constructor 6 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
		this.color = color;
	}

	Stamp(String name, String brand, String shape, String size, String material, String color, String design){
		System.out.println("\nStamp constructor 7 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
		this.color = color;
		this.design = design;
	}

	Stamp(String name, String brand, String shape, String size, String material, String color, String design, String type){
		System.out.println("\nStamp constructor 8 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
		this.color = color;
		this.design = design;
		this.type = type;
	}

	Stamp(String name, String brand, String shape, String size, String material, String color, String design, String type, String handle){
		System.out.println("\nStamp constructor 9 is invoked");
		this.name = name;
		this.brand = brand;
		this.shape = shape;
		this.size = size;
		this.material = material;
		this.color = color;
		this.design = design;
		this.type = type;
		this.handle = handle;
	}

	Stamp(String name, String brand, String shape, String size, String material, String color, String design, String type, String handle, double price){
		System.out.println("\nStamp constructor 10 is invoked");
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

	Stamp(String name, double price){
		System.out.println("\nStamp constructor 11 is invoked");
		this.name = name;
		this.price = price;
	}

	Stamp(String name, String brand, double price){
		System.out.println("\nStamp constructor 12 is invoked");
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	Stamp(String name, String design, String type, double price){
		System.out.println("\nStamp constructor 13 is invoked");
		this.name = name;
		this.design = design;
		this.type = type;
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