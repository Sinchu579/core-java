class NetflixRunner{
	
	public static void main(String show[]){
		
		String[] action = Netflix.stream("Action");
		System.out.println("List of action movies are:");
		
		for(String actionMovies : action){
			System.out.println(actionMovies);
		}
	}
}