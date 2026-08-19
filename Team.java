class Team{
	
	String teamName;
	int noOfMatches;
	int won;
	int lost;
	String nrr;
	int points;
	int last5[];
	
	public void getTeamInfo(){
		System.out.print(teamName + "      " + noOfMatches + "   " + won + "   " + lost + "  " + nrr + "   " + points + "     ");
		
		for(int lastFive : last5){
			System.out.print(lastFive + "   ");
		}
		
		System.out.println();
	}
}