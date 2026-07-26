class CountryRunner{
	
	public static void main(String list[]){
		
		String[] country = Country.getStates("India");
		
		System.out.println("List of states in India are:");
		
		for(String listStates : country){
			System.out.println(listStates);
		}
		
		String[] country1 = Country.getStates("China");
		
		System.out.println("\nList of states in China are:");
		
		for(String listStates : country1){
			System.out.println(listStates);
		}
		
		String[] country2 = Country.getStates("United States of America");
		
		System.out.println("\nList of states in USA are:");
		
		for(String listStates : country2){
			System.out.println(listStates);
		}
		
		String[] country3 = Country.getStates("Bangladesh");
		
		System.out.println("\nList of states in Bangladesh are:");
		
		for(String listStates : country3){
			System.out.println(listStates);
		}
		
		String[] country4 = Country.getStates("Pakistan");
		
		System.out.println("\nList of states in Pakistan are:");
		
		for(String listStates : country4){
			System.out.println(listStates);
		}
		
		String[] country5 = Country.getStates("Nepal");
		
		System.out.println("\nList of states in Nepal are:");
		
		for(String listStates : country5){
			System.out.println(listStates);
		}
	}
}