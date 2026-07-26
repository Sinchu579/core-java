class Netflix{
	
	public static String[] stream(String category){
		
		if(category == "horror"){
			String[] horrorMovies = {"Don't Move", "It's What's Inside", "The Ritual", "Creep", "The Black Phone"};
			return horrorMovies;
		}
		
		else if(category == "romcom"){
			String[] romcomSeries = {"Nobody Wants This", "Emily in Paris", "Mismatched", "King the Land", "XO, Kitty"};
			return romcomSeries;
		}
		
		else if(category == "comedy"){
			String[] comedyMovies = {"I Want You Back", "Palm Springs", "Uncle Frank", "Dating Amber", "Fourth of July"};
			return comedyMovies;
		}
		
		else if(category == "Thriller"){
			String[] thrillerMovies = {"Psycho", "Rebel Ridge", "Vertigo", "Seven", "Chinatown"};
			return thrillerMovies;
		}
		
		else if(category == "Action"){
			String[] actionMovies = {"Godzilla Minus One", "Extraction", "RRR", "Ballerina", "The Old Guard"};
			return actionMovies;
		}
		
		else if(category == "anime"){
			String[] animeMovies = {"One Piece", "Delicious in Dungeon", "My Happy Marriage", "Jujutsu Kaisen", "Death Note"};
			return animeMovies;
		}
		
		else if(category == "crime"){
			String[] crimeStories = {"American Nightmare", "Murdaugh Murders", "Narcos", "The Gentlemen", "Mindhunter"};
			return crimeStories;
		}
		
		else{
			System.out.println(category + " category not found...");
		}
		return null;
	}
}