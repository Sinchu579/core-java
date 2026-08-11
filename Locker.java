class Locker{

	String name;
	String material;
	String color;
	String size;
	String brand;
	String type;
	String lockType;
	String capacity;
	String weight;
	double price;

	Locker(String name, String material, String color, String size, String brand, String type, String lockType, String capacity, String weight, double price){
		System.out.println("\nLocker constructor is invoked");
		this.name = name;
		this.material = material;
		this.color = color;
		this.size = size;
		this.brand = brand;
		this.type = type;
		this.lockType = lockType;
		this.capacity = capacity;
		this.weight = weight;
		this.price = price;
	}

	public void getLockerDetails(){
		System.out.println("locker details started");
		System.out.println("The name is " + name);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The brand is " + brand);
		System.out.println("The type is " + type);
		System.out.println("The lockType is " + lockType);
		System.out.println("The capacity is " + capacity);
		System.out.println("The weight is " + weight);
		System.out.println("The price is " + price);
		System.out.println("locker details ended");
	}
}