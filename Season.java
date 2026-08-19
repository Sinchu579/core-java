class Season{
	
	static int seasonName = 2026;
	Team teams[];
	
	public void getSeasonInfo(){
		System.out.println("Season Info\n");
		System.out.println("Season \n--" + seasonName);		
		System.out.println("\nTeam     M   W   L   NRR     Pts   Last5Matches");
		
		for(Team team: teams){
			team.getTeamInfo();
		}
		
	}
}