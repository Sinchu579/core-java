class SoftDrink{

	String name;
	String brand;
	String flavor;
	String color;
	String size;
	String type;
	String bottleType;
	String quantity;
	double price;
	String country;

	SoftDrink(String name, String brand, String flavor, String color, String size, String type, String bottleType, String quantity, double price, String country){
		System.out.println("\nSoftDrink constructor is invoked");
		this.name = name;
		this.brand = brand;
		this.flavor = flavor;
		this.color = color;
		this.size = size;
		this.type = type;
		this.bottleType = bottleType;
		this.quantity = quantity;
		this.price = price;
		this.country = country;
	}

	public void getSoftDrinkDetails(){
		System.out.println("softDrink details started");
		System.out.println("The name is " + name);
		System.out.println("The brand is " + brand);
		System.out.println("The flavor is " + flavor);
		System.out.println("The color is " + color);
		System.out.println("The size is " + size);
		System.out.println("The type is " + type);
		System.out.println("The bottleType is " + bottleType);
		System.out.println("The quantity is " + quantity);
		System.out.println("The price is " + price);
		System.out.println("The country is " + country);
		System.out.println("softDrink details ended");
	}

}