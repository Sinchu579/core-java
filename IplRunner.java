class IplRunner{
	
	public static void main(String match[]){
		
		Ipl ipl = new Ipl();
		
		Table table = new Table();
		
		Season season = new Season();
		season.seasonName = 2026;
		
		Team team1 = new Team();
		team1.teamName = "RCB";
		team1.noOfMatches = 8;
		team1.won = 6;
		team1.lost = 2;
		team1.nrr = "+1.247";
		team1.points = 12;
		int lastFive[] = {1, 1, 0, 0, 1};
		team1.last5 = lastFive;
		
		Team team2 = new Team();
		team2.teamName = "GG ";
		team2.noOfMatches = 8;
		team2.won = 5;
		team2.lost = 3;
		team2.nrr = "-0.168";
		team2.points = 10;
		int gglastFive[] = {0, 1, 0, 1, 1};
		team2.last5 = gglastFive;
		
		Team team3 = new Team();
		team3.teamName = "DC ";
		team3.noOfMatches = 8;
		team3.won = 4;
		team3.lost = 4;
		team3.nrr = "-0.055";
		team3.points = 8;
		int dclastFive[] = {1, 1, 1, 0, 1};
		team3.last5 = dclastFive;
		
		Team team4 = new Team();
		team4.teamName = "MI ";
		team4.noOfMatches = 8;
		team4.won = 3;
		team4.lost = 5;
		team4.nrr = "+0.059";
		team4.points = 6;
		int milastFive[] = {1, 1, 1, 0, 1};
		team4.last5 = milastFive;
		
		Team team5 = new Team();
		team5.teamName = "UPW";
		team5.noOfMatches = 8;
		team5.won = 2;
		team5.lost = 6;
		team5.nrr = "-1.076";
		team5.points = 4;
		int upwlastFive[] = {1, 1, 1, 0, 1};
		team5.last5 = upwlastFive;
		
		Team teams[] = {team1, team2, team3, team4, team5};
		season.teams = teams;
		
		
		table.season = season;
		
		ipl.table = table;
		
		ipl.getIplInfo();
	}
}