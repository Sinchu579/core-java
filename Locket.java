class Locket{

    String name;
    String material;
    String color;
    String shape;
    String brand;
    String size;
    String design;
    double price;
    String weight;
    String type;

    Locket(String name, String material, String color, String shape, String brand, String size, String design, double price, String weight, String type){
        System.out.println("\nLocket constructor invoked");
        this.name = name;
        this.material = material;
        this.color = color;
        this.shape = shape;
        this.brand = brand;
        this.size = size;
        this.design = design;
        this.price = price;
        this.weight = weight;
        this.type = type;
    }

    public void getLocketDetails(){
        System.out.println("locket details started");
		System.out.println("The name is " + name);
		System.out.println("The material is " + material);
		System.out.println("The color is " + color);
		System.out.println("The shape is " + shape);
		System.out.println("The brand is " + brand);
		System.out.println("The size is " + size);
		System.out.println("The design is " + design);
		System.out.println("The price is " + price);
		System.out.println("The weight is " + weight);
		System.out.println("The type is " + type);
		System.out.println("locket details ended");
    }
}