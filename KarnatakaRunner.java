class KarnatakaRunner{
	
	public static void main(String[] pins){
		
		String name = "Bengaluru Urban";
		int[] city = Karnataka.getPinCodesByCity("Bengaluru Urban");
		if(city != null){
			System.out.println("List of PIN codes of " + name + " city");
			for(int pinCodes : city){
				System.out.println(pinCodes);
		    }
		}
		
		String name1 = "Hassan";
		int[] city1 = Karnataka.getPinCodesByCity(name1);
		if(city != null){
			System.out.println("\nList of PIN codes of " + name1 + " city");
			for(int pinCodes : city1){
				System.out.println(pinCodes);
			}
		}
		
		String name2 = "Kodagu";
		int[] city2 = Karnataka.getPinCodesByCity(name2);
		if(city != null){
			System.out.println("\nList of PIN codes of " + name2 + " city");
			for(int pinCodes : city2){
				System.out.println(pinCodes);
			}
		}
		
		String name3 = "Mandya";
		int[] city3 = Karnataka.getPinCodesByCity(name3);
		if(city != null){
			System.out.println("\nList of PIN codes of " + name3 + " city");
			for(int pinCodes : city3){
				System.out.println(pinCodes);
			}
		}
		
		String name4 = "Mysuru";
		int[] city4 = Karnataka.getPinCodesByCity(name4);
		if(city != null){
			System.out.println("\nList of PIN codes of " + name4 + " city");
			for(int pinCodes : city4){
				System.out.println(pinCodes);
			}
		}
		
		String name5 = "Maddur";
		int[] city5 = Karnataka.getPinCodesByCity(name5);
		if(city5 != null){
			System.out.println("\nList of PIN codes of " + name5 + " city");
			for(int pinCodes : city5){
				System.out.println(pinCodes);
			}
		}else System.out.println(name5 + " is not a city name...");
	}
}